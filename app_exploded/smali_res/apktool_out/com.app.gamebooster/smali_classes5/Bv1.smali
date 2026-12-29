.class public final LBv1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LCv1;

.field public final b:LCv1;


# direct methods
.method public constructor <init>(LCv1;LCv1;)V
    .locals 1

    const-string v0, "previous"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "current"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LBv1;->a:LCv1;

    iput-object p2, p0, LBv1;->b:LCv1;

    return-void
.end method
