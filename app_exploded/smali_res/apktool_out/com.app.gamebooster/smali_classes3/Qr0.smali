.class public final LQr0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LQr0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, LQr0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LQr0;->a:LQr0;

    return-void
.end method


# virtual methods
.method public final a(Lpe2;Landroid/widget/RemoteViews;LIz;I)V
    .locals 5

    instance-of v0, p3, LMH1;

    const-string v1, "setColorFilter"

    const-string v2, "<this>"

    if-eqz v0, :cond_0

    check-cast p3, LMH1;

    iget p1, p3, LMH1;->a:I

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p4, v1, p1}, LHG1;->d(Landroid/widget/RemoteViews;ILjava/lang/String;I)V

    return-void

    :cond_0
    iget-object p1, p1, Lpe2;->a:Landroid/content/Context;

    invoke-interface {p3, p1}, LIz;->a(Landroid/content/Context;)J

    move-result-wide v3

    invoke-static {v3, v4}, LyB2;->a0(J)I

    move-result p1

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, p4, v1, p1}, Landroid/widget/RemoteViews;->setInt(ILjava/lang/String;I)V

    return-void
.end method
