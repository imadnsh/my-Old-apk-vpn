.class public final Lbg2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LEg2;

.field public final b:LtI0;

.field public final c:LtI0;


# direct methods
.method public constructor <init>(LEg2;LtI0;LtI0;)V
    .locals 1

    const-string v0, "typeParameter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "inProjection"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outProjection"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lbg2;->a:LEg2;

    iput-object p2, p0, Lbg2;->b:LtI0;

    iput-object p3, p0, Lbg2;->c:LtI0;

    return-void
.end method
