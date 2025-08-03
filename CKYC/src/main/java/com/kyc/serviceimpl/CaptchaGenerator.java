package com.kyc.serviceimpl;

import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.kyc.model.captchamodel;

import jakarta.servlet.http.HttpServletRequest;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.SecureRandom;
import java.util.Random;

import javax.imageio.ImageIO;

@Service
public class CaptchaGenerator {
	private static final String CHARACTERS = "ABCDEFGHJKLMNPQRSTUVWXYZabcdefghjkmnpqrstuvwxyz23456789!@#$%&*+?";

//	private static final String CHARACTERS = "ABCDEFGHJKLMNPQRSTUVWXYZ23456789!@#$%&*+?";
	private static final int MIN_LENGTH = 3;
	private static final int MAX_LENGTH = 6;
	private static final SecureRandom random = new SecureRandom();

//	public byte[] generateCaptchaImg(HttpServletRequest request) {
		public captchamodel generateCaptchaImg() {
			captchamodel cap=new captchamodel();
		String captcha;
		int length = random.nextInt(MAX_LENGTH - MIN_LENGTH + 1) + MIN_LENGTH;
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
		}
		captcha = sb.toString();
		
//		request.getSession().setAttribute("captcha",captcha);

		ByteArrayOutputStream baos = new ByteArrayOutputStream();

		byte[] imageBytes = null;
		try {
			ImageIO.write(ImgGenerator(captcha), "png", baos);
			imageBytes = baos.toByteArray();

		} catch (IOException e) {
			e.printStackTrace();
			System.out.println("Error Generating Captcha");
		}
		
		cap.setImage(imageBytes);
		cap.setText(captcha);
		return cap;
	}

	public String generateCaptchaText() {
		String captcha;
		int length = random.nextInt(MAX_LENGTH - MIN_LENGTH + 1) + MIN_LENGTH;
		StringBuilder sb = new StringBuilder(length);
		for (int i = 0; i < length; i++) {
			sb.append(CHARACTERS.charAt(random.nextInt(CHARACTERS.length())));
		}
		captcha = sb.toString();

	//	request.getSession().setAttribute("captcha",captcha);

		return captcha;
	}

	public BufferedImage ImgGenerator(String text) {
		int width = 200, height = 50;

		BufferedImage image = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
		Graphics2D g2d = image.createGraphics();

		g2d.setColor(Color.WHITE);
		g2d.fillRect(0, 0, width, height);
		Random random = new Random();

		for (int i = 0; i < 100; i++) {
			int x = random.nextInt(width);
			int y = random.nextInt(height);
			g2d.setColor(new Color(random.nextInt(255), random.nextInt(255), random.nextInt(255)));
			g2d.fillRect(x, y, 2, 2);
		}

		g2d.setFont(new Font("Arial", Font.BOLD, 40));

		AffineTransform affineTransform = new AffineTransform();
		affineTransform.rotate(Math.toRadians(random.nextInt(20) - 10), width / 2.0, height / 2.0);
		g2d.setTransform(affineTransform);
		g2d.setColor(Color.BLACK);
		g2d.setFont(new Font("Arial", Font.BOLD, 40));
		g2d.drawString(text, 30, 40);

		g2d.dispose();
		return image;
	}
}
