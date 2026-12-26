package Question;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class NiveauTest {
    @Test
    void recommencerRemetLeScoreAZero() {
        Niveau n = new BanqueQuestions().getNiveau(1);
        n.repondre(n.getQuestions().get(0), "1");
        assertEquals(1, n.getScore());
        n.recommencer();
        assertEquals(0, n.getScore());
    }
}