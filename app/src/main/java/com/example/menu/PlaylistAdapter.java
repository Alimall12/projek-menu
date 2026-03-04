package com.example.menu;

import android.app.AlertDialog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder> {
    private List<Playlist> playlistList;

    public PlaylistAdapter(List<Playlist> playlistList) {
        this.playlistList = playlistList;
    }

    @NonNull
    @Override
    public PlaylistViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_playlist, parent, false);
        return new PlaylistViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull PlaylistViewHolder holder, int position) {
        Playlist playlist = playlistList.get(position);
        holder.tvName.setText(playlist.getName());
        holder.tvDetails.setText("Playlist • " + playlist.getSongs().size() + " songs");
        holder.ivCover.setImageResource(playlist.getImageResId());

        holder.itemView.setOnClickListener(v -> showPlaylistOptions(v, playlist));
    }

    private void showPlaylistOptions(View view, Playlist playlist) {
        String[] options = {"Play Playlist", "Add/Remove Songs"};
        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
        builder.setTitle(playlist.getName());
        builder.setItems(options, (dialog, which) -> {
            if (which == 0) {
                playPlaylist(view, playlist);
            } else {
                showAddSongsToPlaylistDialog(view, playlist);
            }
        });
        builder.show();
    }

    private void playPlaylist(View view, Playlist playlist) {
        if (playlist.getSongs().isEmpty()) {
            Toast.makeText(view.getContext(), "Playlist is empty", Toast.LENGTH_SHORT).show();
            return;
        }
        SongManager.getInstance().setSongList(playlist.getSongs());
        SongManager.getInstance().setCurrentIndex(0);
        DetailSongActivity.start(view.getContext());
    }

    private void showAddSongsToPlaylistDialog(View view, Playlist playlist) {
        List<Song> allSongs = SongManager.getInstance().getAllSongs();
        String[] songTitles = new String[allSongs.size()];
        boolean[] checkedItems = new boolean[allSongs.size()];

        for (int i = 0; i < allSongs.size(); i++) {
            songTitles[i] = allSongs.get(i).getTitle();
            checkedItems[i] = playlist.getSongs().contains(allSongs.get(i));
        }

        AlertDialog.Builder builder = new AlertDialog.Builder(view.getContext());
        builder.setTitle("Edit Playlist");
        builder.setMultiChoiceItems(songTitles, checkedItems, (dialog, which, isChecked) -> {
            if (isChecked) {
                playlist.addSong(allSongs.get(which));
            } else {
                playlist.getSongs().remove(allSongs.get(which));
            }
        });

        builder.setPositiveButton("Save", (dialog, which) -> {
            PlaylistManager.getInstance().savePlaylists(view.getContext());
            notifyDataSetChanged();
        });
        builder.show();
    }

    @Override
    public int getItemCount() {
        return playlistList.size();
    }

    static class PlaylistViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvDetails;
        ImageView ivCover;

        public PlaylistViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.playlist_name);
            tvDetails = itemView.findViewById(R.id.playlist_details);
            ivCover = itemView.findViewById(R.id.playlist_image);
        }
    }
}