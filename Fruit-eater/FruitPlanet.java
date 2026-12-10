import greenfoot.*;

public class FruitPlanet extends World
{
    public FruitPlanet()
    {
        super(600, 400, 1);

        Luperto babyAdventure = new Luperto();
        addObject(babyAdventure, getWidth() / 2, getHeight() / 2);

        addObject(new Bee(), 300, 0);

        // Fila de 5 abejas
        crearFilaAbejas(5, 60, 100, 120);

        // Fila de 5 delfines
        crearFilaLuperto(1, 60, 200, 120);

        // Fila de 5 lupertos
        crearFilaDelfines(5, 60, 300, 120);
    }

    public void crearFilaAbejas(int cantidad, int x, int y, int separacion)
    {
        for (int i = 0; i < cantidad; i++)
        {
            addObject(new Bee(), x + i * separacion, y);
        }
    }

    public void crearFilaDelfines(int cantidad, int x, int y, int separacion)
    {
        for (int i = 0; i < cantidad; i++)
        {
            addObject(new dolphin(), x + i * separacion, y);
        }
    }

    public void crearFilaLuperto(int cantidad, int x, int y, int separacion)
    {
        for (int i = 0; i < cantidad; i++)
        {
            addObject(new Luperto(), x + i * separacion, y);
        }
    }
}