.class public abstract Lgp2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Llp2;

.field public static final b:Liv;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    new-instance v0, Lmp2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lgp2;->a:Llp2;

    goto :goto_0

    :cond_0
    new-instance v0, Llp2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lgp2;->a:Llp2;

    :goto_0
    new-instance v0, Liv;

    const-string v1, "translationAlpha"

    const/4 v2, 0x6

    const-class v3, Ljava/lang/Float;

    invoke-direct {v0, v1, v2, v3}, Liv;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v0, Lgp2;->b:Liv;

    new-instance v0, Liv;

    const-string v1, "clipBounds"

    const/4 v2, 0x7

    const-class v3, Landroid/graphics/Rect;

    invoke-direct {v0, v1, v2, v3}, Liv;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    return-void
.end method

.method public static a(Landroid/view/View;IIII)V
    .locals 6

    sget-object v0, Lgp2;->a:Llp2;

    move-object v1, p0

    move v2, p1

    move v3, p2

    move v4, p3

    move v5, p4

    invoke-virtual/range {v0 .. v5}, Llp2;->d(Landroid/view/View;IIII)V

    return-void
.end method

.method public static b(ILandroid/view/View;)V
    .locals 1

    sget-object v0, Lgp2;->a:Llp2;

    invoke-virtual {v0, p0, p1}, Llp2;->c(ILandroid/view/View;)V

    return-void
.end method
