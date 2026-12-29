.class public final Lcom/qmdeve/blurview/R$styleable;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qmdeve/blurview/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "styleable"
.end annotation


# static fields
.field public static BlurButtonView:[I = null

.field public static BlurButtonView_android_gravity:I = 0x3

.field public static BlurButtonView_android_icon:I = 0x0

.field public static BlurButtonView_android_text:I = 0x4

.field public static BlurButtonView_android_textColor:I = 0x2

.field public static BlurButtonView_android_textSize:I = 0x1

.field public static BlurButtonView_buttonBlurRadius:I = 0x5

.field public static BlurButtonView_buttonCornerRadius:I = 0x6

.field public static BlurButtonView_buttonIconPadding:I = 0x7

.field public static BlurButtonView_buttonIconSize:I = 0x8

.field public static BlurButtonView_buttonIconTint:I = 0x9

.field public static BlurButtonView_buttonOverlayColor:I = 0xa

.field public static BlurButtonView_buttonTextBold:I = 0xb

.field public static BlurButtonView_buttonTextColorDisabled:I = 0xc

.field public static BlurButtonView_buttonTextColorPressed:I = 0xd

.field public static BlurSwitchButtonView:[I = null

.field public static BlurSwitchButtonView_baseColor:I = 0x0

.field public static BlurSwitchButtonView_solidOffColor:I = 0x1

.field public static BlurSwitchButtonView_solidOnColor:I = 0x2

.field public static BlurSwitchButtonView_useSolidColorMode:I = 0x3

.field public static BlurTitlebarView:[I = null

.field public static BlurTitlebarView_backIcon:I = 0x0

.field public static BlurTitlebarView_backIconTint:I = 0x1

.field public static BlurTitlebarView_centerTitle:I = 0x2

.field public static BlurTitlebarView_menuIcon:I = 0x3

.field public static BlurTitlebarView_menuIconTint:I = 0x4

.field public static BlurTitlebarView_menuText:I = 0x5

.field public static BlurTitlebarView_menuTextColor:I = 0x6

.field public static BlurTitlebarView_showBack:I = 0x7

.field public static BlurTitlebarView_subtitleText:I = 0x8

.field public static BlurTitlebarView_subtitleTextColor:I = 0x9

.field public static BlurTitlebarView_titleText:I = 0xa

.field public static BlurTitlebarView_titleTextColor:I = 0xb

.field public static BlurView:[I = null

.field public static BlurView_blurRadius:I = 0x0

.field public static BlurView_bottomLeftCornerRadius:I = 0x1

.field public static BlurView_bottomRightCornerRadius:I = 0x2

.field public static BlurView_cornerRadius:I = 0x3

.field public static BlurView_downsampleFactor:I = 0x4

.field public static BlurView_overlayColor:I = 0x5

.field public static BlurView_topLeftCornerRadius:I = 0x6

.field public static BlurView_topRightCornerRadius:I = 0x7

.field public static ProgressiveBlurView:[I = null

.field public static ProgressiveBlurView_progressiveBlurRadius:I = 0x0

.field public static ProgressiveBlurView_progressiveDirection:I = 0x1

.field public static ProgressiveBlurView_progressiveLayers:I = 0x2

.field public static ProgressiveBlurView_progressiveOverlayColor:I = 0x3


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    const/16 v0, 0xe

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurButtonView:[I

    const v0, 0x7f04050f

    const v1, 0x7f040639

    const v2, 0x7f040083

    const v3, 0x7f04050e

    filled-new-array {v2, v3, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurSwitchButtonView:[I

    const/16 v0, 0xc

    new-array v0, v0, [I

    fill-array-data v0, :array_1

    sput-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurTitlebarView:[I

    const/16 v0, 0x8

    new-array v0, v0, [I

    fill-array-data v0, :array_2

    sput-object v0, Lcom/qmdeve/blurview/R$styleable;->BlurView:[I

    const v0, 0x7f040482

    const v1, 0x7f040483

    const v2, 0x7f040480

    const v3, 0x7f040481

    filled-new-array {v2, v3, v0, v1}, [I

    move-result-object v0

    sput-object v0, Lcom/qmdeve/blurview/R$styleable;->ProgressiveBlurView:[I

    return-void

    :array_0
    .array-data 4
        0x1010002
        0x1010095
        0x1010098
        0x10100af
        0x101014f
        0x7f0400b3
        0x7f0400b5
        0x7f0400b9
        0x7f0400ba
        0x7f0400bb
        0x7f0400bd
        0x7f0400c3
        0x7f0400c4
        0x7f0400c5
    .end array-data

    :array_1
    .array-data 4
        0x7f04005d
        0x7f04005e
        0x7f0400dc
        0x7f0403df
        0x7f0403e0
        0x7f0403e1
        0x7f0403e2
        0x7f0404ea
        0x7f04054c
        0x7f04054e
        0x7f0405fb
        0x7f0405fd
    .end array-data

    :array_2
    .array-data 4
        0x7f040094
        0x7f04009b
        0x7f04009d
        0x7f04019f
        0x7f0401d7
        0x7f040445
        0x7f04060c
        0x7f04060d
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
