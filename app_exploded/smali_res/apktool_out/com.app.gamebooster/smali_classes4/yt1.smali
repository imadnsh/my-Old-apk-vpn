.class public final Lyt1;
.super Lxt1;
.source "SourceFile"


# instance fields
.field public final c:LzF0;


# direct methods
.method public constructor <init>(LzF0;Ljava/lang/String;)V
    .locals 1

    const-string v0, "thisType"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p2}, Lxt1;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, Lyt1;->c:LzF0;

    return-void
.end method


# virtual methods
.method public final b()LzF0;
    .locals 1

    iget-object v0, p0, Lyt1;->c:LzF0;

    return-object v0
.end method
