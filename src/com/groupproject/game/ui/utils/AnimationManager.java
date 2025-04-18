package com.groupproject.game.ui.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * 动画效果管理器，用于创建和管理游戏中的各种动画效果
 */
public class AnimationManager {
    
    // 存储当前正在运行的动画
    private static List<Timer> activeAnimations = new ArrayList<>();
    
    /**
     * 添加组件进入动画效果（由小变大）
     * @param component 要进行动画的组件
     * @param duration 动画持续时间（毫秒）
     */
    public static void addEntranceAnimation(JComponent component, int duration) {
        // 保存原始大小
        final Dimension originalSize = component.getPreferredSize();
        
        // 设置初始大小为0
        component.setSize(0, 0);
        
        // 创建动画计时器
        Timer timer = new Timer(20, null);
        final int totalFrames = duration / 20;
        final int[] currentFrame = {0};
        
        timer.addActionListener(e -> {
            currentFrame[0]++;
            
            // 计算当前大小
            float progress = (float) currentFrame[0] / totalFrames;
            int width = (int) (originalSize.width * progress);
            int height = (int) (originalSize.height * progress);
            
            // 更新组件大小
            component.setSize(width, height);
            component.revalidate();
            component.repaint();
            
            // 完成动画
            if (currentFrame[0] >= totalFrames) {
                timer.stop();
                component.setSize(originalSize);
                removeActiveAnimation(timer);
            }
        });
        
        // 启动动画
        addActiveAnimation(timer);
        timer.start();
    }
    
    /**
     * 添加点击缩放动画效果（点击时缩小，松开时恢复）
     * @param button 要添加动画的按钮
     */
    public static void addButtonClickAnimation(AbstractButton button) {
        // 保存原始大小
        final Dimension originalSize = button.getPreferredSize();
        
        // 添加按钮按下动画
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(java.awt.event.MouseEvent e) {
                // 按下时缩小按钮
                Dimension clickedSize = new Dimension(
                        (int) (originalSize.width * 0.9),
                        (int) (originalSize.height * 0.9)
                );
                button.setSize(clickedSize);
                button.revalidate();
            }
            
            @Override
            public void mouseReleased(java.awt.event.MouseEvent e) {
                // 松开时恢复原大小
                button.setSize(originalSize);
                button.revalidate();
            }
        });
    }
    
    /**
     * 添加渐变显示动画
     * @param component 要显示的组件
     * @param duration 动画持续时间（毫秒）
     */
    public static void addFadeInAnimation(JComponent component, int duration) {
        // 设置初始透明度
        component.setOpaque(false);
        component.setVisible(true);
        
        // 创建动画计时器
        Timer timer = new Timer(20, null);
        final int totalFrames = duration / 20;
        final int[] currentFrame = {0};
        
        timer.addActionListener(e -> {
            currentFrame[0]++;
            
            // 计算当前透明度
            float alpha = (float) currentFrame[0] / totalFrames;
            
            // 更新组件透明度
            component.setBackground(new Color(
                    component.getBackground().getRed(),
                    component.getBackground().getGreen(),
                    component.getBackground().getBlue(),
                    (int) (alpha * 255)
            ));
            component.repaint();
            
            // 完成动画
            if (currentFrame[0] >= totalFrames) {
                timer.stop();
                component.setOpaque(true);
                component.repaint();
                removeActiveAnimation(timer);
            }
        });
        
        // 启动动画
        addActiveAnimation(timer);
        timer.start();
    }
    
    /**
     * 添加渐变隐藏动画
     * @param component 要隐藏的组件
     * @param duration 动画持续时间（毫秒）
     * @param onComplete 动画完成后的回调
     */
    public static void addFadeOutAnimation(JComponent component, int duration, Runnable onComplete) {
        // 创建动画计时器
        Timer timer = new Timer(20, null);
        final int totalFrames = duration / 20;
        final int[] currentFrame = {0};
        
        timer.addActionListener(e -> {
            currentFrame[0]++;
            
            // 计算当前透明度
            float alpha = 1.0f - (float) currentFrame[0] / totalFrames;
            
            // 更新组件透明度
            component.setBackground(new Color(
                    component.getBackground().getRed(),
                    component.getBackground().getGreen(),
                    component.getBackground().getBlue(),
                    (int) (alpha * 255)
            ));
            component.repaint();
            
            // 完成动画
            if (currentFrame[0] >= totalFrames) {
                timer.stop();
                component.setVisible(false);
                if (onComplete != null) {
                    onComplete.run();
                }
                removeActiveAnimation(timer);
            }
        });
        
        // 启动动画
        addActiveAnimation(timer);
        timer.start();
    }
    
    /**
     * 添加弹跳动画效果
     * @param component 要添加弹跳效果的组件
     * @param amplitude 弹跳振幅
     * @param duration 动画持续时间（毫秒）
     */
    public static void addBounceAnimation(JComponent component, int amplitude, int duration) {
        // 保存原始位置
        final Point originalLocation = component.getLocation();
        
        // 创建动画计时器
        Timer timer = new Timer(20, null);
        final int totalFrames = duration / 20;
        final int[] currentFrame = {0};
        
        timer.addActionListener(e -> {
            currentFrame[0]++;
            
            // 计算当前弹跳位置（使用正弦函数创建弹跳效果）
            float progress = (float) currentFrame[0] / totalFrames;
            double offset = amplitude * Math.sin(progress * Math.PI * 4) * (1 - progress);
            
            // 更新组件位置
            component.setLocation(originalLocation.x, originalLocation.y - (int) offset);
            
            // 完成动画
            if (currentFrame[0] >= totalFrames) {
                timer.stop();
                component.setLocation(originalLocation);
                removeActiveAnimation(timer);
            }
        });
        
        // 启动动画
        addActiveAnimation(timer);
        timer.start();
    }
    
    /**
     * 添加棋子落子动画效果
     * @param panel 棋盘面板
     * @param x 目标位置 x 坐标
     * @param y 目标位置 y 坐标
     * @param stoneRadius 棋子半径
     * @param stoneColor 棋子颜色
     * @param callback 动画完成后的回调
     */
    public static void addStonePlacementAnimation(JPanel panel, int x, int y, int stoneRadius, 
                                                  Color stoneColor, Consumer<Graphics> callback) {
        // 创建动画计时器
        Timer timer = new Timer(16, null);
        final int totalFrames = 10;
        final int[] currentFrame = {0};
        
        // 从高处落下
        final int startY = y - 100;
        
        // 不直接使用getGraphics绘制阴影，放在重绘回调中处理
        panel.repaint();
        
        timer.addActionListener(e -> {
            currentFrame[0]++;
            
            // 计算当前位置（使用二次方函数模拟重力下落）
            float progress = (float) currentFrame[0] / totalFrames;
            int currentY = startY + (int) (Math.pow(progress, 2) * (y - startY));
            
            // 通过回调绘制棋盘和当前位置的棋子
            if (callback != null) {
                panel.repaint();
                callback.accept(panel.getGraphics());
                // 绘制当前位置的棋子
                UIEffectsUtil.draw3DStone(panel.getGraphics(), x, currentY, stoneRadius, stoneColor);
            }
            
            // 完成动画
            if (currentFrame[0] >= totalFrames) {
                timer.stop();
                
                // 最后一帧显示弹跳效果
                for (int i = 0; i < 3; i++) {
                    final int bounceHeight = 5 - (i * 2);
                    if (bounceHeight <= 0) break;
                    
                    try {
                        Thread.sleep(50);
                        panel.repaint();
                        if (callback != null) {
                            callback.accept(panel.getGraphics());
                        }
                        UIEffectsUtil.draw3DStone(panel.getGraphics(), x, y - bounceHeight, stoneRadius, stoneColor);
                        Thread.sleep(50);
                        panel.repaint();
                        if (callback != null) {
                            callback.accept(panel.getGraphics());
                        }
                        UIEffectsUtil.draw3DStone(panel.getGraphics(), x, y, stoneRadius, stoneColor);
                    } catch (InterruptedException ex) {
                        ex.printStackTrace();
                    }
                }
                
                // 完成动画后重绘整个面板
                panel.repaint();
                removeActiveAnimation(timer);
            }
        });
        
        // 启动动画
        addActiveAnimation(timer);
        timer.start();
    }
    
    /**
     * 添加卡片翻转动画
     * @param panel 面板
     * @param duration 动画持续时间
     * @param frontSide 正面内容
     * @param backSide 背面内容
     */
    public static void addFlipAnimation(JPanel panel, int duration, JComponent frontSide, JComponent backSide) {
        // 初始设置
        panel.removeAll();
        panel.add(frontSide);
        panel.revalidate();
        panel.repaint();
        
        // 创建动画计时器
        Timer timer = new Timer(20, null);
        final int totalFrames = duration / 20;
        final int[] currentFrame = {0};
        final boolean[] flipped = {false};
        
        timer.addActionListener(e -> {
            currentFrame[0]++;
            
            // 计算当前旋转角度
            float progress = (float) currentFrame[0] / totalFrames;
            float scale = Math.abs(progress - 0.5f) * 2;
            
            // 当旋转到中间点时切换显示的面
            if (progress >= 0.5 && !flipped[0]) {
                panel.removeAll();
                panel.add(backSide);
                panel.revalidate();
                panel.repaint();
                flipped[0] = true;
            }
            
            // 设置缩放
            if (panel.getGraphics() != null) {
                Graphics2D g2d = (Graphics2D) panel.getGraphics();
                g2d.scale(scale, 1.0);
            }
            
            // 完成动画
            if (currentFrame[0] >= totalFrames) {
                timer.stop();
                panel.removeAll();
                panel.add(backSide);
                panel.revalidate();
                panel.repaint();
                removeActiveAnimation(timer);
            }
        });
        
        // 启动动画
        addActiveAnimation(timer);
        timer.start();
    }
    
    /**
     * 停止所有正在运行的动画
     */
    public static void stopAllAnimations() {
        for (Timer timer : activeAnimations) {
            timer.stop();
        }
        activeAnimations.clear();
    }
    
    /**
     * 添加动画到活动列表
     */
    private static void addActiveAnimation(Timer timer) {
        activeAnimations.add(timer);
    }
    
    /**
     * 从活动列表中移除动画
     */
    private static void removeActiveAnimation(Timer timer) {
        activeAnimations.remove(timer);
    }
} 