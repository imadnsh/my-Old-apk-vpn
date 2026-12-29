.class public final LaH;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:LAN;

.field public c:I

.field public d:Z

.field public final e:LT41;


# direct methods
.method public constructor <init>(Ljava/lang/Object;LAN;LT41;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LaH;->a:Ljava/lang/Object;

    invoke-static {p2}, LAN;->g(LAN;)LAN;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, LaH;->b:LAN;

    const/4 p1, 0x0

    iput p1, p0, LaH;->c:I

    iput-boolean p1, p0, LaH;->d:Z

    iput-object p3, p0, LaH;->e:LT41;

    return-void
.end method
