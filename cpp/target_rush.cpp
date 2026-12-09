namespace {
constexpr int radius = 23;
unsigned state;
int x, y, shots, hits;
unsigned next() {
    state = state * 1664525u + 1013904223u;
    return state >> 8;
}
void relocate() {
    x = radius + int(next() % (640 - radius * 2));
    y = radius + int(next() % (360 - radius * 2));
}
}
extern "C" {
void arena_start(unsigned seed) {
    state = seed;
    shots = hits = 0;
    relocate();
}
int arena_x() { return x; }
int arena_y() { return y; }
int arena_shots() { return shots; }
int arena_hits() { return hits; }
int arena_fire(int pointer_x, int pointer_y) {
    if (pointer_x < 0 || pointer_x > 640 || pointer_y < 0 || pointer_y > 360) return 0;
    ++shots;
    int dx = pointer_x - x;
    int dy = pointer_y - y;
    if (dx * dx + dy * dy > radius * radius) return 0;
    ++hits;
    relocate();
    return 1;
}
}
