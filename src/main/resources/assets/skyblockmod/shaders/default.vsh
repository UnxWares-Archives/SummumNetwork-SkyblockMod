#version 120

varying vec2 position;
varying vec2 texCoord;

void main() {
    position = gl_Vertex.xy;
    gl_Position = gl_ModelViewProjectionMatrix * gl_Vertex;
    texCoord = gl_MultiTexCoord0.xy;
}