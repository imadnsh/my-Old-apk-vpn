.class public final LXs;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:Ljv0;


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljv0;)V
    .locals 1

    const-string v0, "influenceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "channel"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXs;->a:Ljava/lang/String;

    iput-object p2, p0, LXs;->b:Ljv0;

    return-void
.end method
