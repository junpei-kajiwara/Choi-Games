package com.choigames.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

@Controller
@RequestMapping("/games")
public class GamesController {

  @GetMapping("/flipCards")
  public ModelAndView doflipCards() {
    ModelAndView mv = new ModelAndView();
    mv.setViewName("FlipCards");
    return mv;
  }

  @GetMapping("/swapPuzzle")
  public ModelAndView doSwapPuzzle() {
    ModelAndView mv = new ModelAndView();
    mv.setViewName("SwapPuzzle");
    return mv;
  }

  @GetMapping("/carryIt")
  public ModelAndView doCarryIt() {
    ModelAndView mv = new ModelAndView();
    mv.setViewName("CarryIt");
    return mv;
  }

  @GetMapping("/reversiblePiece")
  public ModelAndView doReversiblePiece() {
    ModelAndView mv = new ModelAndView();
    mv.setViewName("ReversiblePiece");
    return mv;
  }

  @GetMapping("/dungeon")
  public ModelAndView doDungeon() {
    ModelAndView mv = new ModelAndView();
    mv.setViewName("Dungeon");
    return mv;
  }
}
