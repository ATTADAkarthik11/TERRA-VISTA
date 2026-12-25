
// ==========================================
// TERRA VISTA - 3D VILLAGE LAND MAP
// ==========================================

// SCENE
const scene = new THREE.Scene();
scene.background = new THREE.Color(0x080d18);

const camera = new THREE.PerspectiveCamera(60, 1, 0.1, 1000);
camera.position.set(8, 10, 12);
camera.lookAt(0, 0, 0);

const renderer = new THREE.WebGLRenderer({ antialias: true });
renderer.setPixelRatio(Math.min(window.devicePixelRatio, 2));
renderer.shadowMap.enabled = true;

const mapContainer = document.getElementById("map3d");
mapContainer.appendChild(renderer.domElement);

// ==========================================
// LIGHTING
// ==========================================

scene.add(new THREE.AmbientLight(0xffffff, 1.5));

const directionalLight = new THREE.DirectionalLight(0x55aaff, 2);
directionalLight.position.set(5, 12, 5);
directionalLight.castShadow = true;
scene.add(directionalLight);

// ==========================================
// GROUND
// ==========================================

const ground = new THREE.Mesh(
    new THREE.PlaneGeometry(20, 14),
    new THREE.MeshStandardMaterial({
        color: 0x14263b,
        side: THREE.DoubleSide
    })
);

ground.rotation.x = -Math.PI / 2;
ground.position.y = -0.1;
ground.receiveShadow = true;
scene.add(ground);

// GRID
const grid = new THREE.GridHelper(20, 20, 0x2674b8, 0x263953);
grid.position.y = 0;
scene.add(grid);

// ==========================================
// VILLAGE ROADS
// ==========================================

const roadMaterial = new THREE.MeshStandardMaterial({
    color: 0x303947,
    roughness: 0.9
});

// Main horizontal road
const mainRoad = new THREE.Mesh(
    new THREE.BoxGeometry(20, 0.08, 1.2),
    roadMaterial
);

mainRoad.position.set(0, 0.02, 3);
scene.add(mainRoad);

// Side connecting road
const sideRoad = new THREE.Mesh(
    new THREE.BoxGeometry(1.2, 0.08, 10),
    roadMaterial
);

sideRoad.position.set(-8, 0.02, -1.5);
scene.add(sideRoad);

// Road center line material
const lineMaterial = new THREE.MeshBasicMaterial({
    color: 0xf5d76e
});

// Main road center marking
const roadLine = new THREE.Mesh(
    new THREE.BoxGeometry(20, 0.02, 0.06),
    lineMaterial
);

roadLine.position.set(0, 0.075, 3);
scene.add(roadLine);

// ==========================================
// TREES
// ==========================================

function createTree(x, z, scale = 1) {

    const trunk = new THREE.Mesh(
        new THREE.CylinderGeometry(
            0.12 * scale,
            0.18 * scale,
            0.9 * scale,
            8
        ),
        new THREE.MeshStandardMaterial({
            color: 0x79502b
        })
    );

    trunk.position.set(x, 0.45 * scale, z);
    trunk.castShadow = true;
    scene.add(trunk);

    const leaves = new THREE.Mesh(
        new THREE.SphereGeometry(0.65 * scale, 12, 12),
        new THREE.MeshStandardMaterial({
            color: 0x16834a,
            roughness: 0.8
        })
    );

    leaves.position.set(x, 1.15 * scale, z);
    leaves.castShadow = true;
    scene.add(leaves);
}

// Trees around village surroundings
createTree(-9, -5, 1.1);
createTree(-9, 1, 0.9);
createTree(-9, 5.5, 1);

createTree(9, -5, 1);
createTree(9, 0, 1.1);
createTree(9, 5.5, 0.9);

createTree(-5, -5.5, 0.8);
createTree(0, -5.5, 1);
createTree(5, -5.5, 0.8);

// ==========================================
// DEMO LAND PLOTS
// ==========================================

const plots = [];

const plotData = [
    { id: "101/1", x: -5, z: 0, color: 0x1685ed },
    { id: "102/2", x: 0, z: 0, color: 0x16a085 },
    { id: "103/1", x: 5, z: 0, color: 0x8e6bd1 }
];

plotData.forEach(data => {

    // Plot geometry
    const geometry = new THREE.BoxGeometry(3.5, 0.3, 3.5);

    const material = new THREE.MeshStandardMaterial({
        color: data.color,
        metalness: 0.2,
        roughness: 0.4
    });

    const plot = new THREE.Mesh(geometry, material);

    plot.position.set(data.x, 0.15, data.z);
    plot.userData.surveyNumber = data.id;
    plot.userData.originalColor = data.color;

    plot.castShadow = true;
    plot.receiveShadow = true;

    scene.add(plot);
    plots.push(plot);

    // SURVEY NUMBER LABEL
    const canvas = document.createElement("canvas");
    const context = canvas.getContext("2d");

    canvas.width = 512;
    canvas.height = 128;

    context.fillStyle = "#ffffff";
    context.font = "bold 64px Arial";
    context.textAlign = "center";
    context.textBaseline = "middle";

    context.fillText(data.id, 256, 64);

    const texture = new THREE.CanvasTexture(canvas);

    const labelMaterial = new THREE.MeshBasicMaterial({
        map: texture,
        transparent: true,
        side: THREE.DoubleSide,
        depthWrite: false
    });

    const label = new THREE.Mesh(
        new THREE.PlaneGeometry(2.5, 0.65),
        labelMaterial
    );

    label.rotation.x = -Math.PI / 2;
    label.position.set(data.x, 0.38, data.z);

    scene.add(label);
});

// ==========================================
// CAMERA MOVEMENT
// ==========================================

const currentTarget = new THREE.Vector3(0, 0, 0);
const desiredTarget = new THREE.Vector3(0, 0, 0);

const desiredCameraPosition = new THREE.Vector3(8, 10, 12);

function focusOnPlot(plot) {

    desiredTarget.set(
        plot.position.x,
        0,
        plot.position.z
    );

    desiredCameraPosition.set(
        plot.position.x + 4,
        5,
        plot.position.z + 6
    );
}

// ==========================================
// PLOT HIGHLIGHT
// ==========================================

let selectedPlot = null;

function highlightPlot(surveyNumber) {

    plots.forEach(plot => {

        if (plot.userData.surveyNumber === surveyNumber) {

            plot.material.color.setHex(0xffffff);
            plot.material.emissive.setHex(0x1685ed);
            plot.material.emissiveIntensity = 0.5;

            selectedPlot = plot;
            focusOnPlot(plot);

        } else {

            plot.material.color.setHex(plot.userData.originalColor);
            plot.material.emissive.setHex(0x000000);
            plot.material.emissiveIntensity = 0;
        }

    });
}

// ==========================================
// MOUSE DRAG
// ==========================================

let isDragging = false;
let previousX = 0;
let previousY = 0;

renderer.domElement.addEventListener("pointerdown", event => {

    isDragging = true;

    previousX = event.clientX;
    previousY = event.clientY;

});

window.addEventListener("pointerup", () => {
    isDragging = false;
});

renderer.domElement.addEventListener("pointermove", event => {

    if (!isDragging) return;

    const deltaX = event.clientX - previousX;
    const deltaY = event.clientY - previousY;

    camera.position.x -= deltaX * 0.015;
    camera.position.z += deltaY * 0.015;

    desiredCameraPosition.copy(camera.position);

    previousX = event.clientX;
    previousY = event.clientY;

});

// ==========================================
// MOUSE ZOOM
// ==========================================

renderer.domElement.addEventListener("wheel", event => {

    event.preventDefault();

    const direction = event.deltaY > 0 ? 1.08 : 0.92;

    const offset = camera.position.clone().sub(currentTarget);
    offset.multiplyScalar(direction);

    desiredCameraPosition.copy(currentTarget).add(offset);

}, { passive: false });

// ==========================================
// CLICK ON LAND PLOTS
// ==========================================

const raycaster = new THREE.Raycaster();
const mouse = new THREE.Vector2();

renderer.domElement.addEventListener("click", event => {

    const rect = renderer.domElement.getBoundingClientRect();

    mouse.x = ((event.clientX - rect.left) / rect.width) * 2 - 1;
    mouse.y = -((event.clientY - rect.top) / rect.height) * 2 + 1;

    raycaster.setFromCamera(mouse, camera);

    const intersections = raycaster.intersectObjects(plots);

    if (intersections.length > 0) {

        const surveyNumber =
            intersections[0].object.userData.surveyNumber;

        highlightPlot(surveyNumber);

        document.getElementById("surveyInput").value = surveyNumber;

        searchLand();
    }

});

// ==========================================
// RESPONSIVE RESIZE
// ==========================================

function resizeMap() {

    const width = mapContainer.clientWidth;
    const height = mapContainer.clientHeight;

    if (width === 0 || height === 0) return;

    camera.aspect = width / height;
    camera.updateProjectionMatrix();

    renderer.setSize(width, height);
}

window.addEventListener("resize", resizeMap);
resizeMap();

// ==========================================
// ANIMATION LOOP
// ==========================================

function animate() {

    requestAnimationFrame(animate);

    camera.position.lerp(desiredCameraPosition, 0.06);
    currentTarget.lerp(desiredTarget, 0.06);

    camera.lookAt(currentTarget);

    renderer.render(scene, camera);
}

animate();
