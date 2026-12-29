.class public final LiQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/media/Spatializer$OnSpatializerStateChangedListener;


# instance fields
.field public final synthetic a:LoQ;


# direct methods
.method public constructor <init>(LoQ;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LiQ;->a:LoQ;

    return-void
.end method


# virtual methods
.method public final onSpatializerAvailableChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    sget-object p1, LoQ;->j:LEg1;

    iget-object p1, p0, LiQ;->a:LoQ;

    invoke-virtual {p1}, LoQ;->e()V

    return-void
.end method

.method public final onSpatializerEnabledChanged(Landroid/media/Spatializer;Z)V
    .locals 0

    sget-object p1, LoQ;->j:LEg1;

    iget-object p1, p0, LiQ;->a:LoQ;

    invoke-virtual {p1}, LoQ;->e()V

    return-void
.end method
