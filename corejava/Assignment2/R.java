class Shape {
    void draw() {
        System.out.println("shape");
    }
}

class Circle extends Shape {
    void draw() {
        System.out.println("circle");
    }
}

class Main {
    public static void main(String[] args) {
        Shape ob = new Circle();  
        ob.draw();
    }
}