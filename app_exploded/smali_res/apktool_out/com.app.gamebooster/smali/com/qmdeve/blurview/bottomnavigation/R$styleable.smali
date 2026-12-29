.class public final Lcom/qmdeve/blurview/bottomnavigation/R$styleable;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/qmdeve/blurview/bottomnavigation/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "styleable"
.end annotation


# static fields
.field public static BlurBottomNavigationView:[I = null

.field public static BlurBottomNavigationView_item_iconSize:I = 0x0

.field public static BlurBottomNavigationView_item_textBold:I = 0x1

.field public static BlurBottomNavigationView_item_textSize:I = 0x2

.field public static BlurBottomNavigationView_menu:I = 0x3

.field public static BlurBottomNavigationView_navBlurRadius:I = 0x4

.field public static BlurBottomNavigationView_navOverlayColor:I = 0x5

.field public static BlurBottomNavigationView_navSelectedColor:I = 0x6

.field public static BlurBottomNavigationView_navUnselectedColor:I = 0x7


# direct methods
.method public static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/qmdeve/blurview/bottomnavigation/R$styleable;->BlurBottomNavigationView:[I

    return-void

    :array_0
    .array-data 4
        0x7f0402f9
        0x7f0402fa
        0x7f0402fb
        0x7f0403dc
        0x7f040425
        0x7f040426
        0x7f040427
        0x7f040428
    .end array-data
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
