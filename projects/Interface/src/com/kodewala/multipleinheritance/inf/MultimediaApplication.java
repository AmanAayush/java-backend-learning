/*5.Multimedia Application

Create interfaces:

IAudioPlayer
IVideoPlayer
Requirements
IAudioPlayer

Method:

playAudio()
IVideoPlayer

Method:

playVideo()
VLCMediaPlayer class

Implement both interfaces.

Task

Demonstrate:

one class implementing multiple interfaces
overriding both methods
use of @Override*/
package com.kodewala.multipleinheritance.inf;

interface IAudioPlayer
{
	void playAudio();
}
interface IVideoPlayer 
{
	void playVideo();
}
class VLCMediaPlayer implements IAudioPlayer,IVideoPlayer 
{

	@Override
	public void playVideo() 
	{
		
		System.out.println("Playing Video.....");
	}

	@Override
	public void playAudio() 
	{
		System.out.println("Playing Audio......");
		
	}
	
	
}
public class MultimediaApplication {

	public static void main(String[] args) {
		/*IAudioPlayer audio=new VLCMediaPlayer();
		IVideoPlayer video=new VLCMediaPlayer();*/
		VLCMediaPlayer vlc=new VLCMediaPlayer();
		vlc.playVideo();
		vlc.playAudio();
	}

}
