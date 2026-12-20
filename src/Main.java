
static void main(String[] args) {
ders[] pazartesidersleri = {
       new ders("ingilizce", "Duygu Ergen", 87),
       new ders("ingilizce", "Duygu Ergen", 87),
       new ders("konuşma almanca", "hakan kardaş", 87),
       new ders("konuşma almanca", "hakan kardaş", 87), new ders("gramer almanca", "derya kırsoy", 68),
        new ders("gramer almanca", "derya kırsoy", 68),
       new ders("yazma almanca", "şeyma büyükdere", 88),
       new ders("yazma almanca", "şeyma büyükdere", 88)
        };
gün pazartesi = new gün("pazartesi", 8, pazartesidersleri);

ders[] saliDersleri = {
        new ders("okuma almanca", "yeliz çekinmez", 88),
         new ders("okuma almanca", "yeliz çekinmez", 88),
        new ders("matematik", "harun yavuz", 91),
        new ders("matematik", "harun yavuz", 91),
         new ders("beden", "yılmaz yavuz", 100),
         new ders("beden", "yılmaz yavuz", 100),
         new ders("konuşma almanca", "hakan kardaş", 87),
         new ders("konuşma almanca", "hakan kardaş", 87)
        };
 gün sali = new gün("sali", 8, saliDersleri);

        ders[] çrbDersleri = {
                new ders("bilişim", "özgür demir", 96),
                new ders("bilişim", "özgür demir", 96),
                new ders("yazma almanca", "şeyma büyükdere", 88),
                new ders("yazma almanca", "şeyma büyükdere", 88),
                new ders("rehberlik", "şeyma büyükdere", 100),
                new ders("matematik", "harun yavuz", 91),
                new ders("edebiyat", "mustafa tekin", 86),
                new ders("edebiyat", "mustafa tekin", 86)
        };
        gün çrb = new gün("çrb", 8, çrbDersleri);

        ders[] prbDersleri = {
                new ders("okuma almanca", "yeliz çekinmez", 88),
                new ders("okuma almanca", "yeliz çekinmez", 88),
                new ders("ingilizce", "Duygu Ergen", 87),
                new ders("ingilizce", "Duygu Ergen", 87),
                new ders("gramer almanca", "derya kırsoy", 68),
                new ders("gramer almanca", "derya kırsoy", 68),
                new ders("müzik", "aysel çalışkan", 100),
                new ders("müzik", "aysel çalışkan", 100)
        };
        gün prb = new gün("prb", 8, prbDersleri);

        ders[] cumaDersleri = {
                new ders("bilişim", "özgür demir", 96),
                new ders("bilişim", "özgür demir", 96),
                new ders("edebiyat", "mustafa tekin", 86),
                new ders("edebiyat", "mustafa tekin", 86),
                new ders("yazma almanca", "şeyma büyükdere", 88),
                new ders("yazma almanca", "şeyma büyükdere", 88),
                new ders("okuma almanca", "yeliz çekinmez", 88),
                new ders("okuma almanca", "yeliz çekinmez", 88)
        };
        gün cuma = new gün("cuma", 8, cumaDersleri);

        gün[] hafta = {pazartesi, sali, çrb, prb, cuma};

        for (gün g : hafta) {
            System.out.println("=== " + g.günadi + " (" + g.derssaati + " saat) ===");
            for (ders d : g.dersler) {
                System.out.println(d.ad + " - " + d.ogretmen + " - " + d.not);
            }
            System.out.println();
        }
    }
