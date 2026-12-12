document.addEventListener("DOMContentLoaded", () => {
    document.querySelectorAll("[data-confirm]").forEach((el) => {
        el.addEventListener("click", (event) => {
            const message = el.getAttribute("data-confirm") || "Confirmer cette action ?";
            if (!window.confirm(message)) {
                event.preventDefault();
            }
        });
    });

    document.querySelectorAll('form[data-validate="positive-int"]').forEach((form) => {
        form.addEventListener("submit", (event) => {
            const inputs = form.querySelectorAll("[data-positive]");
            for (const input of inputs) {
                const value = Number(input.value);
                if (!Number.isFinite(value) || value <= 0) {
                    event.preventDefault();
                    window.alert("Veuillez saisir une valeur strictement supérieure à 0.");
                    input.focus();
                    return;
                }
            }
        });
    });
});
