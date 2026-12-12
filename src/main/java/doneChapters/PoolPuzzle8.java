package doneChapters;

public interface PoolPuzzle8 {
}

interface Nose {
    int iMethod();
}

abstract class Picasso implements Nose {
    public int iMethod() {
        return 7;
    }
}

class Clowns extends Picasso {}

class Acts extends Picasso {
    public int iMethod() {
        return 5;
    }
}