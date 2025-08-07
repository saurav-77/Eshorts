import { Avatar } from "@material-ui/core";
import ArrowBackIcon from "@material-ui/icons/ArrowBack";
import MoreVertIcon from "@material-ui/icons/MoreVert";
import ThumbUpIcon from "@material-ui/icons/ThumbUp";
import ThumbDownIcon from "@material-ui/icons/ThumbDown";
import InsertCommentIcon from "@material-ui/icons/InsertComment";
import NearMeIcon from "@material-ui/icons/NearMe";
import React, { useRef, useState } from "react";
import "./Video.css";

function Video({ id, src, userid, title, like, dislike, share, comment }) {
  const [playing, setPlaying] = useState(false);
  const [follow, setFollow] = useState(false);

  const videoRef = useRef(null);
  const handleVideoPress = () => {
    if (playing) {
      setPlaying(false);
      videoRef.current.pause();
    } else {
      videoRef.current.play();
      setPlaying((play) => !play);
    }
  };

  const handleSubscribe = () => {
    setFollow((sub) => !sub);
  };

  return (
    <div className="video">
      <video
        id={id}
        className="video__player"
        onClick={handleVideoPress}
        loop
        ref={videoRef}
        src={src}
      />

      <div className="eshorts-container">
        <div className="eshorts-video-top">
          <div className="eshorts-video-top-icon">
            <ArrowBackIcon />
          </div>
          <div className="eshorts-video-top-icon">
            <MoreVertIcon />
          </div>
        </div>
        <div className="eshorts-video-side-icons">
          <div className="eshorts-video-side-icon">
            <ThumbUpIcon />
            <p>{like}</p>
          </div>
          <div className="eshorts-video-side-icon">
            <ThumbDownIcon />
            <p>{dislike}</p>
          </div>
          <div className="eshorts-video-side-icon">
            <InsertCommentIcon />
            <p>{comment}</p>
          </div>

          <div className="eshorts-video-side-icon">
            <NearMeIcon />
            <p>{share}</p>
          </div>
        </div>
        <div className="eshort-bottom">
          <div className="eshorts-details">
            <Avatar
              src={
                "https://lh3.googleusercontent.com/ogw/ADGmqu8BCzU8GejYorGqXeu98A1kfEFYKFT85I3_9KJBzfw=s32-c-mo"
              }
            />
            <p>{userid}</p>
            <button
              style={{
                background: follow ? "red" : "hsla(0,0%,69.4%,.609)",
              }}
              onClick={handleSubscribe}
            >
              {follow ? "Following" : "Follow"}
            </button>
          </div>
          <div className="eshort-desc">
            <p className="description">{title}</p>
          </div>
        </div>
      </div>
    </div>
  );
}

export default Video;
