const menuToggle = document.querySelector(".menu-toggle");
const primaryNav = document.querySelector(".primary-nav");

menuToggle.addEventListener("click", () => {
    const expanded = menuToggle.getAttribute("aria-expanded") === "true";
    menuToggle.setAttribute("aria-expanded", String(!expanded));
    menuToggle.setAttribute("aria-label", expanded ? "Open navigation" : "Close navigation");
    primaryNav.classList.toggle("is-open", !expanded);
});

primaryNav.addEventListener("click", (event) => {
    if (event.target.closest("a")) {
        menuToggle.setAttribute("aria-expanded", "false");
        menuToggle.setAttribute("aria-label", "Open navigation");
        primaryNav.classList.remove("is-open");
    }
});

const typedRole = document.querySelector(".typed-role");
const roles = ["Java Developer", "Full Stack Developer", "Backend Developer"];
const reduceMotion = window.matchMedia("(prefers-reduced-motion: reduce)").matches;

if (!reduceMotion) {
    let roleIndex = 0;
    let characterIndex = roles[0].length;
    let deleting = true;

    const typeNextRole = () => {
        const role = roles[roleIndex];
        characterIndex += deleting ? -1 : 1;
        typedRole.textContent = role.slice(0, characterIndex);

        if (characterIndex === 0) {
            deleting = false;
            roleIndex = (roleIndex + 1) % roles.length;
        } else if (characterIndex === roles[roleIndex].length) {
            deleting = true;
            window.setTimeout(typeNextRole, 1450);
            return;
        }

        window.setTimeout(typeNextRole, deleting ? 48 : 78);
    };

    window.setTimeout(typeNextRole, 1450);
}

const revealElements = document.querySelectorAll(".reveal");
if ("IntersectionObserver" in window && !reduceMotion) {
    const revealObserver = new IntersectionObserver((entries, observer) => {
        entries.forEach((entry) => {
            if (entry.isIntersecting) {
                entry.target.classList.add("is-visible");
                observer.unobserve(entry.target);
            }
        });
    }, { threshold: 0.12 });
    revealElements.forEach((element) => revealObserver.observe(element));
} else {
    revealElements.forEach((element) => element.classList.add("is-visible"));
}

const scrollTopButton = document.querySelector(".scroll-top");
window.addEventListener("scroll", () => {
    scrollTopButton.classList.toggle("is-visible", window.scrollY > 560);
}, { passive: true });
scrollTopButton.addEventListener("click", () => window.scrollTo({ top: 0, behavior: reduceMotion ? "instant" : "smooth" }));
document.querySelector("#current-year").textContent = String(new Date().getFullYear());