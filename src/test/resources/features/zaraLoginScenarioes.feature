Feature: Zara Login Test

  @scene1
  Scenario: Kullanıcı Giriş
    Given Zara anasayfasına gidilir
    And "zaraLogin@AcceptCookies" tıklanır
    #And "zaraLogin@GirisYapButton" tıklanır
    #And "zaraLogin@emailInput" alanına "ceren941oktay@gmail.com" yazılır
    #And "zaraLogin@passwordInput" alanına "Cercem123" yazılır
    #And "zaraLogin@OturumAcButton" tıklanır
    And "zaraLogin@AraButton" tıklanır
    And "zaraLogin@AraButtonInput" alanına "AYAKKABİ" yazılır
    And "zaraLogin@AyakkabıSub" tıklanır
    And "zaraLogin@AyakkabıPicture" tıklanır
    #And Yeni sekme açılır ve ona geçiş yapılır
    And "zaraLogin@EkleButton" tıklanır
    And "zaraLogin@SizeButton" tıklanır
    And "zaraLogin@SepetiGor" tıklanır
    And sepete gidilir
    And Ayakkabının sepette olduğunu doğrula
    And "zaraLogin@DeleteButton" tıklanır
    And Ayakkabının silindiğini doğrula
    #And "zaraLogin@SepetBosMesaj" görüntülenmelidir

  @scene2
  Scenario Outline: Çoklu Urun Ekleme
    Given Zara anasayfasına gidilir
    And "zaraLogin@AcceptCookies" tıklanır
    And "zaraLogin@MenuButton" tıklanır
    And "<CinsiyetButton>" tıklanır
    And "<IndirimButton>" tıklanır
    And "<UrunResmiKey>" tıklanır
    And "<UrunEkleButton>" tıklanır
    And "<UrunBedenButton>" tıklanır
    And "<SiparisButton>" tıklanır
    And sepete gidilir
    And "<BeklenenUrun>" sepette olduğunu doğrula

    Examples:
    | CinsiyetButton        | IndirimButton      | UrunResmiKey       |  UrunEkleButton     | UrunBedenButton      | SiparisButton      | BeklenenUrun |
    | zaraLogin@KadınButton | zaraLogin@KadinInd | zaraLogin@KadinPic | zaraLogin@KadinEkle | zaraLogin@KadinBeden | zaraLogin@KadinSip |   İNTERLOK MİDİ ELBİSE  |
    | zaraLogin@ErkekButton | zaraLogin@ErkekInd | zaraLogin@ErkekPic | zaraLogin@ErkekEkle | zaraLogin@ErkekBeden | zaraLogin@ErkekSip | ELASTİK SOYUT DESENLİ GÖMLEK |

