.class public final Lcom/app/gamebooster/widgets/GamesMediumWidgetReceiver;
.super Lch0;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/app/gamebooster/widgets/GamesMediumWidgetReceiver;",
        "Lch0;",
        "<init>",
        "()V",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final b:Luf0;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Lch0;-><init>()V

    new-instance v0, Luf0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Luf0;-><init>(I)V

    iput-object v0, p0, Lcom/app/gamebooster/widgets/GamesMediumWidgetReceiver;->b:Luf0;

    return-void
.end method


# virtual methods
.method public final b()LLg0;
    .locals 1

    iget-object v0, p0, Lcom/app/gamebooster/widgets/GamesMediumWidgetReceiver;->b:Luf0;

    return-object v0
.end method

.method public final onDeleted(Landroid/content/Context;[I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appWidgetIds"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Lch0;->onDeleted(Landroid/content/Context;[I)V

    const-string v0, "optimization_medium"

    invoke-static {p1, v0, p2}, LTs2;->b(Landroid/content/Context;Ljava/lang/String;[I)V

    return-void
.end method

.method public final onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appWidgetManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appWidgetIds"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2, p3}, Lch0;->onUpdate(Landroid/content/Context;Landroid/appwidget/AppWidgetManager;[I)V

    const-string p2, "optimization_medium"

    invoke-static {p1, p2, p3}, LTs2;->c(Landroid/content/Context;Ljava/lang/String;[I)V

    return-void
.end method
