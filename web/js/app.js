// Client-side interactions
console.log("CMS Web Architecture Loaded.");

function addDummyCase() {
    alert("In a full build, this opens a modal fetching data via backend Servlets seamlessly. Currently displaying static flow view!");
}

// Add simple hover animations or real-time polling effects
document.addEventListener("DOMContentLoaded", () => {
    // Reveal animation
    const panel = document.querySelector('.main-content');
    if(panel) {
        panel.style.opacity = '0';
        panel.style.transform = 'translateY(20px)';
        setTimeout(() => {
            panel.style.transition = 'all 0.6s cubic-bezier(0.4, 0, 0.2, 1)';
            panel.style.opacity = '1';
            panel.style.transform = 'translateY(0)';
        }, 100);
    }
});
