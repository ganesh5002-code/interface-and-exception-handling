
interface Vehicle {
    public void start();
    public void stop();
}

class car implements Vehicle {
    public void start() {
        System.out.println("The car starts by pressing the accelerator pedal or the start button.");
    }
    public void stop() {
        System.out.println("The car stops by pressing down the break pedal.");
    }
}

class bike implements Vehicle {
    public void start() {
        System.out.println("The bike starts by moving the two pedals.");
    }
    public void stop() {
        System.out.println("The bike stops by stopping the movement of your legs on the pedals.");
    }
}

class main {
    public static void main(String[] args) {
        Vehicle[] v = {new car(), new bike()};
        for(int i = 0; i<v.length; i++) {
            v[i].start();
            v[i].stop();
        }
    }
}