<?php
function loadPNG($imgname)
{
    $im = @imagecreatefrompng($imgname); /* Attempt to open */
    if (!$im) { /* See if it failed */
        $im  = imagecreatetruecolor(185, 30); /* Create a blank image */
        $bgc = imagecolorallocate($im, 0xFF, 0xFF, 0xFF);
        $tc  = imagecolorallocate($im, 0x00, 0x00, 0x00);
        imagefilledrectangle($im, 0, 0, 185, 30, $bgc);
        imagestring($im, 2, 5, 5, "Error cargando $imgname", $tc);
    }
    return $im;
}

function imageLineThick($image, $x1, $y1, $x2, $y2, $color, $thick = 1)
{

    if ($thick == 1) {
        return imageline($image, $x1, $y1, $x2, $y2, $color);
    }
    $t = $thick / 2 - 0.5;
    if ($x1 == $x2 || $y1 == $y2) {
        return imagefilledrectangle($image, round(min($x1, $x2) - $t), round(min($y1, $y2) - $t), round(max($x1, $x2) + $t), round(max($y1, $y2) + $t), $color);
    }
    $k = ($y2 - $y1) / ($x2 - $x1); //y = kx + q
    $a = $t / sqrt(1 + pow($k, 2));
    $points = array(
        round($x1 - (1+$k)*$a), round($y1 + (1-$k)*$a),
        round($x1 - (1-$k)*$a), round($y1 - (1+$k)*$a),
        round($x2 + (1+$k)*$a), round($y2 - (1-$k)*$a),
        round($x2 + (1-$k)*$a), round($y2 + (1+$k)*$a),
    );
    imagefilledpolygon($image, $points, 4, $color);
    return imagepolygon($image, $points, 4, $color);
}

function drawProtesis($img, $posicion, $color) {
  switch ($posicion) {
  	case 1:
        imageLineThick($img, 5, 150, 795, 150, $color, 3);
        imageLineThick($img, 5, 165, 795, 165, $color, 3);
        break;
    case 2:
        imageLineThick($img, 5, 188, 795, 188, $color, 3);
        imageLineThick($img, 5, 203, 795, 203, $color, 3);
        break;
    case 3:
        imageLineThick($img, 5, 375, 795, 375, $color, 3);
        imageLineThick($img, 5, 390, 795, 390, $color, 3);
        break;
    case 4: 
        imageLineThick($img, 5, 413, 795, 413, $color, 3);
        imageLineThick($img, 5, 428, 795, 428, $color, 3);
        break;
    default:
  	return false;
  }
  return true;
}
//function cargarBrushesMuelas() {
//  $brush_top    = imagecreatefrompng("brushes_dent/brush_top.png");
//  $brush_center = imagecreatefrompng("brushes_dent/brush_central.png");
//  $brush_bottom = imagecreatefrompng("brushes_den/brush_down.png");
//  $brush_left   = imagecreatefrompng("brushes_den/brush_left.png");
//  $brush_right  = imagecreatefrompng("brushes_den/brush_right.png");
//}

header('Content-Type: image/png');
$img = loadPNG("Dentigrama.png");

$white    = imagecolorallocate($img, 0xFF, 0xFF, 0xFF);
$blue     = imagecolorallocate($img, 0x00, 0x00, 0xFF);
$red      = imagecolorallocate($img, 0xFF, 0x00, 0x00);
$black 	  = imagecolorallocate($img, 0x00, 0x00, 0x00);

//for ($i = 20; $i < 35; $i++) {
//	for ($y = 50; $y < 65; $y++) {
//  imagesetpixel($img, $i, $y, $red);
//  }
//  }

  $brush_top_muela    = imagecreatefrompng("brushes_dent/muela_brush_top.png");
  $brush_center_muela = imagecreatefrompng("brushes_dent/muela_brush_central.png");
  $brush_bottom_muela = imagecreatefrompng("brushes_dent/muela_brush_down.png");
  $brush_left_muela   = imagecreatefrompng("brushes_dent/muela_brush_left.png");
  $brush_right_muela  = imagecreatefrompng("brushes_dent/muela_brush_right.png");
  
  $brush_top_diente     = imagecreatefrompng("brushes_dent/diente_brush_top.png");
  $brush_bottom_diente  = imagecreatefrompng("brushes_dent/diente_brush_down.png");
  $brush_left_diente    = imagecreatefrompng("brushes_dent/diente_brush_left.png");
  $brush_right_diente   = imagecreatefrompng("brushes_dent/diente_brush_right.png");
  
  $brush_xcross = imagecreatefrompng("brushes_dent/xcross_brush.png");
  $brush_arrow  = imagecreatefrompng("brushes_dent/arrow_brush.png");
  $brush_crown  = imagecreatefrompng("brushes_dent/crown_brush.png");

  
  imagesetbrush($img, $brush_top_muela);
  imagefilter($brush_top_muela, IMG_FILTER_COLORIZE, 0x00, 0x00, 0xFF);
  imageline($img, 32, 150, 32, 150, IMG_COLOR_BRUSHED);
    
  imagesetbrush($img, $brush_bottom_muela);
  imagefilter($brush_bottom_muela, IMG_FILTER_COLORIZE, 0x00, 0x00, 0xFF);
  imageline($img, 32, 166, 32, 168, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_left_muela);
  imagefilter($brush_left_muela, IMG_FILTER_COLORIZE, 0xFF, 0x00, 0x00);
  imageline($img, 17, 158, 18, 158, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_right_muela);
  imagefilter($brush_right_muela, IMG_FILTER_COLORIZE, 0xFF, 0x00, 0x00);
  imageline($img, 46, 158, 46, 158, IMG_COLOR_BRUSHED);
    
  imagesetbrush($img,$brush_center_muela);
//  imageline($img, 32, 158, 33, 158, IMG_COLOR_BRUSHED);
  imagefilter($brush_center_muela, IMG_FILTER_COLORIZE, 0xFF, 0x00, 0x00);
  imageline($img, 130, 158, 131, 158, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img,$brush_top_diente);
  imagefilter($brush_top_diente, IMG_FILTER_COLORIZE, 0xFF, 0x00, 0x00);
  imageline($img, 278, 152, 278, 152, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_bottom_diente);
  imagefilter($brush_bottom_diente, IMG_FILTER_COLORIZE, 0x00, 0x00, 0xFF);
  imageline($img, 277, 165, 277, 165, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_right_diente);
  imagefilter($brush_right_diente, IMG_FILTER_COLORIZE, 0x00, 0x00, 0xFF);
  imageline($img, 339, 159, 339, 160, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_left_diente);
  imagefilter($brush_left_diente, IMG_FILTER_COLORIZE, 0xFF, 0x00, 0x00);
  imageline($img, 314, 159, 314, 159, IMG_COLOR_BRUSHED);

  imagesetbrush($img, $brush_xcross);
  imagefilter($brush_xcross, IMG_FILTER_COLORIZE, 0x00, 0x00, 0xFF);
  imageline($img, 229, 158, 229, 158, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_arrow);
  imagefilter($brush_arrow, IMG_FILTER_COLORIZE, 0xFF, 0x00, 0x00);
  imageline($img, 179, 158, 179, 158, IMG_COLOR_BRUSHED);
  
  imagesetbrush($img, $brush_crown);
  imagefilter($brush_crown, IMG_FILTER_COLORIZE, 0x00, 0x00, 0xFF);
  imageline($img, 81, 158, 81, 158, IMG_COLOR_BRUSHED);
   
  drawProtesis($img, 3, $blue);
  drawProtesis($img, 4, $red);
  
imagepng($img);
imagedestroy($brush_top_muela);
imagedestroy($brush_bottom_muela);
imagedestroy($brush_left_muela);
imagedestroy($brush_right_muela);
imagedestroy($brush_center_muela);
imagedestroy($brush_left_diente);
imagedestroy($brush_right_diente);
imagedestroy($brush_top_diente);
imagedestroy($brush_bottom_diente);
imagedestroy($brush_xcross);
imagedestroy($brush_arrow);
imagedestroy($brush_crown);
imagedestroy($img);

?>
