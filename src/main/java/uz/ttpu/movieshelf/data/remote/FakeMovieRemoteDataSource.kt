package uz.ttpu.movieshelf.data.remote

class FakeMovieRemoteDataSource:
        MovieRemoteDataSource{
    override suspend fun fetchMovies(): List<MovieDto> {
}