package uz.ttpu.movieshelf.data.remote

class MovieDto {
    val id: Int = 0
    val title: String = ""
    val releaseDate: String = ""
    val score: Double = 0.0

}
interface MovieRemoteDataSource{
    suspend fun fetchMovies(): List<MovieDto>
}
