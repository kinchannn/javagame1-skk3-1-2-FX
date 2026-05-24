import javafx.scene.image.Image;
import java.util.*;

/**
 * 地面０１
 * <pre>
 * 32ドットのいろいろな地面を扱います。
 * 静的な一般的な地面です。
 * <pre>
 */
public class KSpriteJ01 extends KSpriteJ00 implements KConstant {

	/**
	 * イメージ初期化
	 * <pre>
	 * イメージの取り込みを行います。
	 * </pre>
	 */
	public static void initImage() {

		Image imageJ01 = null;
		Image imageJ02 = null;
		Image imageJ03 = null;
		Image imageJ05 = null;
		Image imageJ06 = null;
		Image imageJ07 = null;
		Image imageJ08 = null;
		Image imageJ11 = null;
		Image imageJ12 = null;
		Image imageJ21 = null;
		Image imageJ22 = null;
		Image imageK02 = null;
		Image imageK03 = null;

		imageJ01 = KImage.getImage("image/imageJ01.gif");
		imageJ02 = KImage.getImage("image/imageJ02.gif");
		imageJ03 = KImage.getImage("image/imageJ03.gif");
		imageJ05 = KImage.getImage("image/imageJ05.gif");
		imageJ06 = KImage.getImage("image/imageJ06.gif");
		imageJ07 = KImage.getImage("image/imageJ07.gif");
		imageJ08 = KImage.getImage("image/imageJ08.gif");
		imageJ11 = KImage.getImage("image/imageJ11.gif");
		imageJ12 = KImage.getImage("image/imageJ12.gif");
		imageJ21 = KImage.getImage("image/imageJ21.gif");
		imageJ22 = KImage.getImage("image/imageJ22.gif");

		KSpriteJ01.setImage(KSpriteJ01.class, new Image[]{
			imageJ01,
			imageJ02,
			imageJ03,
			imageJ05,
			imageJ06,
			imageJ07,
			imageJ08,
			imageJ11,
			imageJ12,
			imageJ21,
			imageJ22
		});

	} // end initImage

	/**
	 * コンストラクタ
	 */
	public KSpriteJ01(KPanel panel, double x, int image){

		super(panel);

		int tekiImage = -1;

		tekiImage = (image == J01)? 0: tekiImage;
		tekiImage = (image == J02)? 1: tekiImage;
		tekiImage = (image == J03)? 2: tekiImage;
		tekiImage = (image == J05)? 3: tekiImage;
		tekiImage = (image == J06)? 4: tekiImage;
		tekiImage = (image == J07)? 5: tekiImage;
		tekiImage = (image == J08)? 6: tekiImage;
		tekiImage = (image == J11)? 7: tekiImage;
		tekiImage = (image == J12)? 8: tekiImage;
		tekiImage = (image == J21)? 9: tekiImage;
		tekiImage = (image == J22)?10: tekiImage;

		setImage(tekiImage);

		super.setLayoutX(x);
		super.setLayoutY(-128);

	} // end KSpriteJ01

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// スーパークラスを呼び出す
		// 移動はスーパークラスで制御
		super.run();

	}

}
