#version 150

in vec3 aPosition;
in vec4 aColor;

uniform mat4 iModelView;
uniform mat4 iProjection;

out vec4 vertexColor;

void main() {
    gl_Position = iProjection * iModelView * vec4(aPosition, 1.0);
    vertexColor = aColor;
}
