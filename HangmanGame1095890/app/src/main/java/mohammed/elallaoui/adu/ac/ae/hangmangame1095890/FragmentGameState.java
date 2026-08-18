package mohammed.elallaoui.adu.ac.ae.hangmangame1095890;

import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

public class FragmentGameState extends Fragment {
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View view = inflater.inflate(R.layout.fragment_game_state, container, false);

        return view;

    }

    @Override
    public void onStart() {
        super.onStart();

        View fragmentView = getView( );
        TextView gameStateTV = fragmentView.findViewById( R.id.state_of_game );
        MainActivity fragmentActivity = ( MainActivity ) getActivity( );
        gameStateTV.setText( fragmentActivity.getGame( )
                .currentIncompleteWord( ) );
    }
}