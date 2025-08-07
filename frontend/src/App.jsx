import { useEffect, useState } from "react";
import "./App.css";
import Video from "./component/Video";
// import axios from "axios";

function App() {
  const [ytVideo, setYtVideo] = useState([
    {
      _id: "6891fdb96801f5bd0ae70cb8",
      userid: "srvkr",
      url: "https://res.cloudinary.com/dagevzncj/video/upload/v1754398136/p3xnsh0d55suecsr7yzo.mp4",
      title: "c++ vs python",
      likes: 0,
      dislikes: 0,
    },
    {
      _id: "68939a3a5f602dea2b001708",
      userid: "srvkr",
      url: "https://res.cloudinary.com/dagevzncj/video/upload/v1754503737/jn6ijzbqfkfxehmah6oe.mp4",
      title:
        "java vs other language funny video #funny video #programming language",
      likes: 0,
      dislikes: 0,
    },
  ]);

  // useEffect(() => {
  //   async function fetchVideos() {
  //     const response = await axios
  //       .get("/api/v1/videos")
  //       .then((res) => res.data)
  //       .catch((err) => console.log(err));
  //     //console.log(response);

  //     setYtVideo(response);
  //     return response;
  //   }
  //   fetchVideos();
  // }, []);
  return (
    <div className="app">
      <div className="app__videos">
        {ytVideo.map((vid) => (
          <Video
            id={vid._id}
            src={vid.url}
            userid={vid.userid}
            title={vid.title}
            like={vid.likes}
            dislike={vid.dislike}
            comment={vid.comments}
            share={vid.shares}
          />
        ))}
      </div>
    </div>
  );
}

export default App;
