Function trackresetnew%()
    Local local0.bezier
    Local local1%
    trackdelete()
    For local0 = Each bezier
        bezierdelete(local0)
    Next
    tracksky = $00
    trackground = $00
    trackweather = $00
    trackfogcolorr = $00
    trackfogcolorg = $00
    trackfogcolorb = $00
    trackfogintensity = 0.0
    trackloadtextures()
    worldnew(tracksky, trackground, $00)
    objectdeleteall()
    powerupdeleteall()
    weapondeleteall()
    trackdelete()
    curbezier = beziernew(472.0, 512.0, 492.0, 512.0, 552.0, 512.0, 532.0, 512.0)
    For local1 = $00 To $03 Step $01
        hideentity(curbezier\h[local1])
    Next
    For local1 = 0 To 1
        hideentity(curbezier\hl[local1])
    Next
    tracknew($00, $00, 30.0, 2.5, 4.0, $FFFFFFFF, $0A)
    objectupdate()
    trackupdate()
    lightentity(track, $40, $40, $40)
    lightentity(trackwall, $40, $40, $40)
    Return $00
End Function
