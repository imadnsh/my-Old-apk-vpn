.class public final LWn1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljj1;

.field public final b:Ljq2;

.field public final c:LuF;

.field public d:LzZ1;

.field public e:LXn1;


# direct methods
.method public constructor <init>(Ljj1;Ljq2;LIU;)V
    .locals 0

    const-string p3, "listener"

    invoke-static {p1, p3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWn1;->a:Ljj1;

    iput-object p2, p0, LWn1;->b:Ljq2;

    sget-object p1, LJU;->a:LAP;

    invoke-static {p1}, LZI;->b(LHG;)LuF;

    move-result-object p1

    iput-object p1, p0, LWn1;->c:LuF;

    return-void
.end method
