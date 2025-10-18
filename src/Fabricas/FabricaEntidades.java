package Fabricas;

import Logica.Silueta;
import Logica.Jugador;
import Enemigo.DemonioRojo;
import Enemigo.Fantasma;
import Enemigo.Kamakichi;
import Enemigo.Moghera;
import Enemigo.RanaDeFuego;
import Enemigo.TrollAmarillo;
import Enemigo.Calabaza;
import Obstaculo.Escalera;
import Obstaculo.Pared;
import Obstaculo.ParedDestructible;
import Obstaculo.SueloResbaladizo;
import Obstaculo.Trampa;
import PowerUp.Fruta;
import PowerUp.PocionAzul;
import PowerUp.PocionRoja;
import PowerUp.PocionVerde;
import PowerUp.VidaExtra;
import Proyectil.BolaDeFuego;
import Proyectil.BolaDeNieve;
import Proyectil.Bomba;
import Plataforma.PlataformaEstatica;
import Plataforma.PlataformaMovil;
import Plataforma.PlataformaQuebradiza;

public class FabricaEntidades {

    protected FabricaSpritesOriginal fabricaSprites;

    public FabricaEntidades(FabricaSpritesOriginal fabricaSprites) {
        this.fabricaSprites = fabricaSprites;
    }

    public Silueta getSilueta(int numeroRuta) {
        Sprites spritesSilueta = fabricaSprites.getSilueta(numeroRuta);
        Silueta silueta = new Silueta(spritesSilueta);
        return silueta;
    }

    public Jugador getJugador(int x, int y) {
        Sprites spritesJugador = fabricaSprites.getJugador();
        Jugador jugador = new Jugador(spritesJugador, x, y);
        return jugador;
    }

    public Escalera getEscalera(int x, int y) {
        Sprites spritesEscalera = fabricaSprites.getEscalera();
        Escalera escalera = new Escalera(spritesEscalera, x, y);
        return escalera;
    }

    public Pared getPared(int x, int y) {
        Sprites spritesPared = fabricaSprites.getPared();
        Pared pared = new Pared(spritesPared, x, y);
        return pared;
    }

    public ParedDestructible getParedDestructible(int x, int y) {
        Sprites spritesParedDestructible = fabricaSprites.getParedDestructible();
        ParedDestructible paredDestructible = new ParedDestructible(spritesParedDestructible, x, y);
        return paredDestructible;
    }

    public SueloResbaladizo getSueloResbaladizo(int x, int y) {
        Sprites spritesSueloResbaladizo = fabricaSprites.getSueloResbaladizo();
        SueloResbaladizo sueloResbaladizo = new SueloResbaladizo(spritesSueloResbaladizo, x, y);
        return sueloResbaladizo;
    }

    public Trampa getTrampa(int x, int y) {
        Sprites spritesTrampa = fabricaSprites.getTrampa();
        Trampa trampa = new Trampa(spritesTrampa, x, y);
        return trampa;
    }

    public PocionAzul getPocionAzul(int x, int y) {
        Sprites spritesPocionAzul = fabricaSprites.getPocionAzul();
        PocionAzul pocionAzul = new PocionAzul(spritesPocionAzul, x, y);
        return pocionAzul;
    }

    public PocionVerde getPocionVerde(int x, int y) {
        Sprites spritesPocionVerde = fabricaSprites.getPocionVerde();
        PocionVerde pocionVerde = new PocionVerde(spritesPocionVerde, x, y);
        return pocionVerde;
    }

    public PocionRoja getPocionRoja(int x, int y) {
        Sprites spritesPocionRoja = fabricaSprites.getPocionRoja();
        PocionRoja pocionRoja = new PocionRoja(spritesPocionRoja, x, y);
        return pocionRoja;
    }

    public VidaExtra getVidaExtra(int x, int y) {
        Sprites spritesVidaExtra = fabricaSprites.getVidaExtra();
        VidaExtra vidaExtra = new VidaExtra(spritesVidaExtra, x, y);
        return vidaExtra;
    }

    public Fruta getFruta(int x, int y) {
        Sprites spritesFruta = fabricaSprites.getFruta();
        Fruta fruta = new Fruta(spritesFruta, x, y);
        return fruta;
    }

    public Moghera getMoghera(int x, int y) {
        Sprites spritesMoghera = fabricaSprites.getMoghera();
        Moghera moghera = new Moghera(spritesMoghera, x, y);
        return moghera;
    }

    public Kamakichi getKamakichi(int x, int y) {
        Sprites spritesKamakichi = fabricaSprites.getKamakichi();
        Kamakichi kamakichi = new Kamakichi(spritesKamakichi, x, y);
        return kamakichi;
    }

    public DemonioRojo getDemonioRojo(int x, int y) {
        Sprites spritesDemonioRojo = fabricaSprites.getDemonioRojo();
        DemonioRojo demonioRojo = new DemonioRojo(spritesDemonioRojo, x, y);
        return demonioRojo;
    }

    public TrollAmarillo getTrollAmarillo(int x, int y) {
        Sprites spritesTrollAmarillo = fabricaSprites.getTrollAmarillo();
        TrollAmarillo trollAmarillo = new TrollAmarillo(spritesTrollAmarillo, x, y);
        return trollAmarillo;
    }

    public RanaDeFuego getRanaDeFuego(int x, int y) {
        Sprites spritesRanaDeFuego = fabricaSprites.getRanaDeFuego();
        RanaDeFuego ranaDeFuego = new RanaDeFuego(spritesRanaDeFuego, x, y);
        return ranaDeFuego;
    }

    public Calabaza getCalabaza(int x, int y) {
        Sprites spritesCalabaza = fabricaSprites.getCalabaza();
        Calabaza calabaza = new Calabaza(spritesCalabaza, x, y);
        return calabaza;
    }

    public Fantasma getFantasma(int x, int y) {
        Sprites spritesFantasma = fabricaSprites.getFantasma();
        Fantasma fantasma = new Fantasma(spritesFantasma, x, y);
        return fantasma;
    }

    public PlataformaMovil getPlataformaMovil(int x, int y, int puntaje) {
        Sprites spritesPlataformaMovil = fabricaSprites.getPlataformaMovil();
        PlataformaMovil plataformaMovil = new PlataformaMovil(spritesPlataformaMovil, x, y, puntaje);
        return plataformaMovil;
    }

    public PlataformaEstatica getPlataformaEstatica(int x, int y) {
        Sprites spritesPlataformaEstatica = fabricaSprites.getPlataformaEstatica();
        PlataformaEstatica plataformaEstatica = new PlataformaEstatica(spritesPlataformaEstatica, x, y);
        return plataformaEstatica;
    }

    //si plataforma tiene altura mayor que 1 entonces sus bordes son tratados como una pared
    //pienso agregar casos especiales para la busqueda de los sprites de plataformas con determinada altura y largo
    public PlataformaEstatica getPlataformaEstatica(int x, int y, int largo, int alto) {
        Sprites spritesPlataformaEstatica = fabricaSprites.getPlataformaEstatica();
        PlataformaEstatica plataformaEstatica = new PlataformaEstatica(spritesPlataformaEstatica, x, y);
        return plataformaEstatica;
    }

    public PlataformaQuebradiza getPlataformaQuebradiza(int x, int y, int puntaje) {
        Sprites spritesPlataformaQuebradiza = fabricaSprites.getPlataformaQuebradiza();
        PlataformaQuebradiza plataformaQuebradiza = new PlataformaQuebradiza(spritesPlataformaQuebradiza, x, y,
                puntaje);
        return plataformaQuebradiza;
    }

    public BolaDeNieve getBolaDeNieve(int x, int y) {
        Sprites spritesBolaDeNieve = fabricaSprites.getBolaDeNieve();
        BolaDeNieve bolaDeNieve = new BolaDeNieve(spritesBolaDeNieve, x, y);
        return bolaDeNieve;
    }

    public BolaDeFuego getBolaDeFuego(int x, int y) {
        Sprites spritesBolaDeFuego = fabricaSprites.getBolaDeFuego();
        BolaDeFuego bolaDeFuego = new BolaDeFuego(spritesBolaDeFuego, x, y);
        return bolaDeFuego;
    }

    public Bomba getBomba(int x, int y) {
        Sprites spritesBomba = fabricaSprites.getBomba();
        Bomba bomba = new Bomba(spritesBomba, x, y);
        return bomba;
    }

}
