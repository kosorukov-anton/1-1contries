package org.post;

public class Country {
    private  String name;
    private double area;
    private long population;
    private String capitalName;
    private long capitalPopulation;

    //********************************
    //со столицей
    Country(String name, double area, long population, String capitalName, long capitalPopulation) {
        setName(name); setArea(area); setPopulation(population); setCapital(capitalName, capitalPopulation);
    }
    //без столицы
    Country(String name, double area, long population) {
        this(name, area, population, null, 0L);
    }

    //******************************
    public String getName() {return name;}
    public double getArea() {return area;}
    public long getPopulation() {return population;}
    public String getCapitalName() {return capitalName;}
    public long getCapitalPopulation() {return capitalPopulation;}

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название страны не может быть пустым");
        }
        this.name = name;
    }

    public void setArea(double area) {
        if (area <= 0) {
            throw new IllegalArgumentException("Площадь должна быть строго больше нуля");
        }
        this.area = area;
    }

    public void setPopulation(long population) {
        if (population < 0) {
            throw new IllegalArgumentException("Население не может быть отрицательным");
        }
        this.population = population;
    }

    public void setCapital(String capitalName, long capitalPopulation) {
        if (capitalName == null || capitalName.trim().isEmpty()) {
            this.capitalName = null; this.capitalPopulation = 0L; return;
        }
        if (capitalPopulation < 0) {
            throw new IllegalArgumentException("Население столицы не может быть отрицательным");
        }
        this.capitalName = capitalName; this.capitalPopulation = capitalPopulation;
    }

    //если при создании area не может быть <=0, то зачем тут поверка?
    public double getPopulationDensity() {
        if (area <= 0 || population <= 0) {
            throw new IllegalStateException("Невозможно вычислить плотность: некорректные данные");
        }
        return (double) population/area;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(": ").append(area).append(" км²");
        if (population > 0) { sb.append(", население: ").append(population); }
        if (capitalName != null && capitalPopulation > 0) {
            sb.append("\nСтолица: ").append(capitalName) .append(", население: ").append(capitalPopulation);
        }
        return sb.toString();
    }

}
