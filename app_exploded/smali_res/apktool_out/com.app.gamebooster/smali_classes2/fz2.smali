.class public final Lfz2;
.super Ljava/lang/Object;

# interfaces
.implements LW01;
.implements LZT;


# static fields
.field public static final b:Lfz2;


# instance fields
.field public a:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lfz2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lfz2;->b:Lfz2;

    return-void
.end method


# virtual methods
.method public G(LTs;)LV01;
    .locals 1

    new-instance p1, Lzi;

    iget-object v0, p0, Lfz2;->a:Landroid/content/Context;

    invoke-direct {p1, v0, p0}, Lzi;-><init>(Landroid/content/Context;LZT;)V

    return-object p1
.end method

.method public a()Ljava/lang/Class;
    .locals 1

    const-class v0, Ljava/io/InputStream;

    return-object v0
.end method

.method public b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/io/InputStream;

    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    return-void
.end method

.method public c(ILandroid/content/res/Resources$Theme;Landroid/content/res/Resources;)Ljava/lang/Object;
    .locals 0

    invoke-virtual {p3, p1}, Landroid/content/res/Resources;->openRawResource(I)Ljava/io/InputStream;

    move-result-object p1

    return-object p1
.end method
