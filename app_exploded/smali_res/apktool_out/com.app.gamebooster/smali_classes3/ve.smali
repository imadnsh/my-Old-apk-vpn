.class public final Lve;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lve;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lve;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lve;->a:Lve;

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/Map;)Landroid/widget/RemoteViews;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Landroid/util/SizeF;",
            "+",
            "Landroid/widget/RemoteViews;",
            ">;)",
            "Landroid/widget/RemoteViews;"
        }
    .end annotation

    new-instance v0, Landroid/widget/RemoteViews;

    invoke-direct {v0, p1}, Landroid/widget/RemoteViews;-><init>(Ljava/util/Map;)V

    return-object v0
.end method
