package mohammed.elallaoui.adu.ac.ae.hangmangame1095890;

import android.annotation.SuppressLint;
import android.app.FragmentManager;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    private HangMan game;
    private TextView status, gameStateTV, gameResultTV;
    private EditText input;
    FragmentManager fragmentManager = getFragmentManager( );

    // GameResultFragment grFragment;
    private Editable userText;
    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        if ( game == null )
            game = new HangMan(HangMan.DEFAULT_GUESSES);
        setContentView(R.layout.activity_main);
        status = findViewById(R.id.status);
        //now show the number of attempts

        status.setText("" +HangMan.DEFAULT_GUESSES);
        // setContentView(R.layout.activity_main);
        if( findViewById(R.id.game_state) != null){

        }

    }
    public HangMan getGame( ) {
        return game;
    }

    @SuppressLint("WrongViewCast")
    public void startGame(View view){
        gameResultTV = findViewById(R.id.gameResultTV);
        input = findViewById( R.id.letter );
        //make input as editable
        userText = input.getText( );
        if( userText != null && userText.length( ) > 0 ) {
            // update number of guesses left
            char letter = userText.charAt( 0 );
            game.guess( letter );
            status.setText( "" + game.getGuessesLeft() );

            // update incomplete word
            gameStateTV = findViewById( R.id.state_of_game );
            gameStateTV.setText( game.currentIncompleteWord( ) );

            // clear EditText
            input.setText( "" );
            // check if there is only one guess left
            if( game.getGuessesLeft( ) == 1 )
                gameResultTV.setText("ONLY 1 LEFT!");

            int result = game.gameOver( );
            if( result != 0 ) /* game is over */ {

                // update TextView in result fragment
                if( result == 1 )
                    gameResultTV.setText( "YOU WON" );
                else if( result == -1 )
                    gameResultTV.setText( "YOU LOST" );

                // delete hint in EditText
                input.setHint( "" );
            }

        }

    }
}