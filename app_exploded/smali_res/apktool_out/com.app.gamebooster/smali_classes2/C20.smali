.class public final LC20;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LB20;

.field public final b:Lte0;


# direct methods
.method public constructor <init>(LB20;LU81;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LC20;->a:LB20;

    iput-object p3, p0, LC20;->b:Lte0;

    return-void
.end method


# virtual methods
.method public final a(LB20;Ljava/lang/String;)V
    .locals 1

    const-string v0, "eventName"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LC20;->a:LB20;

    if-ne p1, v0, :cond_0

    const-string p1, "onURLReceived"

    invoke-virtual {p1, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, LC20;->b:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    :cond_0
    return-void
.end method
