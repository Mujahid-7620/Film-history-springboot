package com.Mujahid.Mongodbrest14.model;

import java.util.List;

import org.springframework.data.mongodb.core.mapping.Document;
@Document(collection="films")
public class Film {
	private String filmId;
	private String filmName;
	private int releaseYear;
	private String genre;
	private String director;
	private List<String> starCast;
	private String music;
	private float imdbRating;
	public String getFilmId() {
		return filmId;
	}
	public void setFilmId(String filmId) {
		this.filmId = filmId;
	}
	public String getFilmName() {
		return filmName;
	}
	public void setFilmName(String filmName) {
		this.filmName = filmName;
	}
	public int getReleaseYear() {
		return releaseYear;
	}
	public void setReleaseYear(int releaseYear) {
		this.releaseYear = releaseYear;
	}
	public String getGenre() {
		return genre;
	}
	public void setGenre(String genre) {
		this.genre = genre;
	}
	public String getDirector() {
		return director;
	}
	public void setDirector(String director) {
		this.director = director;
	}
	public List<String> getStarCast() {
		return starCast;
	}
	public void setStarCast(List<String> starCast) {
		this.starCast = starCast;
	}
	public String getMusic() {
		return music;
	}
	public void setMusic(String music) {
		this.music = music;
	}
	public float getImdbRating() {
		return imdbRating;
	}
	public void setImdbRating(float imdbRating) {
		this.imdbRating = imdbRating;
	}
	
}
