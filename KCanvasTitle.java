//import javafx.scene.image.Image;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontPosture;

/**
 * タイトル
 */
public class KCanvasTitle extends KCanvas implements KConstant {

	/** 時間 */
	private		int			time				= 0;

	/** 前景色 */
	private		Color		colorForeground		= Color.YELLOW;

	/** フォント */	
	private		Font		font				= Font.font("Dialog", FontPosture.ITALIC, 48);

	/**
	 * コンストラクタ
	 */
	public KCanvasTitle(KPanel panel){

		super(panel, WIDTH, HEIGHT);

	}

	/**
	 * 初期化
	 * <pre>
	 * 時間を戻します。
	 * </pre>
	 */
	public void init(){

		time = 0;

	} // end init

	/**
	 * 実行
	 * <pre>
	 * 当オブジェクトのふるまいを決定します。
	 * 継承先で定義をしてください。
	 * <pre>
	 */
	public void run(){

		// 時間＋１
		time++;

		// 時間計算
		time = (time > 1800)?0: time;

		// GraphicsContextを取得
		GraphicsContext gc = super.getGraphicsContext2D();

		// クリア
		gc.clearRect(0, 0, WIDTH, HEIGHT);

		// 3.2秒
		if(time < 192){

			// 何もしない

		// 3.3秒
		}else if(time < 198){

			// 3.2秒
			if(time == 192){

				// 効果音をスタート
				((KCtrlSKK)panel.getKCtrl()).startWaveAlpha();

			}

			// 時間
			int time1 = time - 192;

			// 色
			gc.setFill(this.colorForeground);

			// 位置
			double y00 = 200 - time1 * 25;
			double y01 = time1 * 20;
			double y10 = 200;
			double y11 = time1 * 5;

			// 塗りつぶし
			gc.fillRect(424, y00, 144, y01);
			gc.fillRect(424, y10, 144, y11);

		// 3.4秒
		}else if(time < 204){

			// 時間
			int time1 = time - 198;

			// 色
			gc.setFill(this.colorForeground);

			// 位置
			double y00 = 80;
			double y01 = (6 - time1) * 25;
			double y10 = 200 + time1 * 5;
			double y11 = (6 - time1) * 5;

			// 塗りつぶし
			gc.fillRect(424, y00, 144, y01);
			gc.fillRect(424, y10, 144, y11);

		} // end if

		// 2秒
		if(time < 120){

			// 何もしない

		// 3秒
		}else if(time < 180){

			// フォント
			gc.setFont(this.font);

			// 色
			gc.setFill(this.colorForeground);

			// 位置
			double y = 0;

			// 交互に表示
			if(time % 4 < 2){
				// 位置を計算
				y = (time - 120) * 3.5;
			// 交互に表示
			}else{
				// 位置を計算
				y = 800 - (time - 120) * 10;
			}

			// 文字列を表示
			gc.fillText("ακι２", 424, y);

		} // end if

	} // end paint
}
