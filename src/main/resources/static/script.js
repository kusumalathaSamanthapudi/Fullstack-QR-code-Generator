
// Access HTML elements

const qrForm = document.getElementById("qrForm");
const textInput = document.getElementById("text");
const widthInput = document.getElementById("width");
const heightInput = document.getElementById("height");

const generateBtn = document.getElementById("generateBtn");
const downloadBtn = document.getElementById("downloadBtn");

const qrImage = document.getElementById("qrImage");
const result = document.getElementById("result");
const errorMessage = document.getElementById("errorMessage");

let imageUrl = null;
let lastGeneratedParams = null;


// Listen for form submission

qrForm.addEventListener("submit", async function (event) {

    event.preventDefault();

    const text = textInput.value;
    const width = Number(widthInput.value);
    const height = Number(heightInput.value);

    errorMessage.hidden = true;
    result.hidden = true;

    lastGeneratedParams = null;

    if (imageUrl !== null) {
        URL.revokeObjectURL(imageUrl);
        imageUrl = null;
    }

    // Frontend validation

    if (text.trim() === "") {
        showError("Text cannot be empty");
        return;
    }

    if (text.length > 500) {
        showError("Text cannot exceed 500 characters");
        return;
    }

    if (!Number.isInteger(width) ||
        width < 100 || width > 1000) {

        showError("Width must be between 100 and 1000 pixels");
        return;
    }

    if (!Number.isInteger(height) ||
        height < 100 || height > 1000) {

        showError("Height must be between 100 and 1000 pixels");
        return;
    }

    // Display loading state

    generateBtn.disabled = true;
    generateBtn.textContent = "Generating...";

    try {

        // Construct query parameters

        const params = new URLSearchParams({
            text: text,
            width: width,
            height: height
        });

        // Send HTTP request to Spring Boot

        const response = await fetch(`/generate?${params}`);

        // Handle backend errors

        if (!response.ok) {

            const error = await response.json().catch(() => null);

            throw new Error(
                error?.message || "Unable to generate QR code"
            );
        }

        // Verify response type

        const contentType =
            response.headers.get("content-type") || "";

        if (!contentType.startsWith("image/png")) {
            throw new Error("Unexpected response from server");
        }

        // Convert response into an image

        const blob = await response.blob();

        imageUrl = URL.createObjectURL(blob);

        qrImage.src = imageUrl;

        // Remember successfully generated parameters

        lastGeneratedParams = params.toString();

        // Display QR code

        result.hidden = false;

    } catch (error) {

        showError(error.message);

    } finally {

        generateBtn.disabled = false;
        generateBtn.textContent = "Generate QR Code";
    }
});


// Download the generated QR code

downloadBtn.addEventListener("click", function () {

    if (lastGeneratedParams === null) {
        showError("Generate a QR code first");
        return;
    }

    const link = document.createElement("a");

    link.href = `/download?${lastGeneratedParams}`;

    link.download = "qrcode.png";

    document.body.appendChild(link);

    link.click();

    link.remove();
});


// Display error messages

function showError(message) {

    errorMessage.textContent = message;

    errorMessage.hidden = false;
}
