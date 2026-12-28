#version 150

uniform vec4 uTint;

in vec4 vertexColor;

out vec4 fragColor;

void main() {
    fragColor = vertexColor * uTint;
}
