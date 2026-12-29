.class public final LT01;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LQ01;

.field public final b:Ljava/lang/String;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQ01;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "model"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "path"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "property"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT01;->a:LQ01;

    iput-object p2, p0, LT01;->b:Ljava/lang/String;

    iput-object p3, p0, LT01;->c:Ljava/lang/String;

    iput-object p4, p0, LT01;->d:Ljava/lang/Object;

    iput-object p5, p0, LT01;->e:Ljava/lang/Object;

    return-void
.end method
