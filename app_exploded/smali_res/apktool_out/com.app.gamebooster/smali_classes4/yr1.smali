.class public final Lyr1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lyr1;

.field public static b:Ljava/util/ArrayList;

.field public static c:Ljava/util/ArrayList;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lyr1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lyr1;->a:Lyr1;

    return-void
.end method


# virtual methods
.method public final a(Landroid/text/Layout;Landroid/graphics/Canvas;Landroid/graphics/Path;Landroid/graphics/Paint;)V
    .locals 7

    const-string v0, "layout"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "canvas"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p3, :cond_1

    sget-object v0, Lyr1;->b:Ljava/util/ArrayList;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lyr1;->b:Ljava/util/ArrayList;

    :cond_0
    sget-object v0, Lyr1;->c:Ljava/util/ArrayList;

    if-nez v0, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, Lyr1;->c:Ljava/util/ArrayList;

    :cond_1
    sget-object v3, Lyr1;->b:Ljava/util/ArrayList;

    sget-object v4, Lyr1;->c:Ljava/util/ArrayList;

    move-object v1, p1

    move-object v2, p2

    move-object v5, p3

    move-object v6, p4

    invoke-static/range {v1 .. v6}, LyX0;->w(Landroid/text/Layout;Landroid/graphics/Canvas;Ljava/util/List;Ljava/util/List;Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method
