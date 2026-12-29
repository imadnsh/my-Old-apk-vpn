.class public Ldt0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LFm0;


# direct methods
.method public constructor <init>(LFm0;)V
    .locals 1

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Ldt0;->a:LFm0;

    return-void
.end method
