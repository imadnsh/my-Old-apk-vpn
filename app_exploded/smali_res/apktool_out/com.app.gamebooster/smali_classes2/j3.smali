.class public abstract Lj3;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:Lh11;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/16 v0, 0xa

    int-to-float v0, v0

    sput v0, Lj3;->a:F

    sget-object v1, Le11;->a:Le11;

    sget-object v2, Lh3;->j:Lh3;

    invoke-static {v1, v2}, LC90;->S(Lh11;LHe0;)Lh11;

    move-result-object v1

    const/4 v2, 0x1

    sget-object v3, Li3;->j:Li3;

    invoke-static {v1, v2, v3}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    invoke-static {v1, v0, v2, v3}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v0

    sput-object v0, Lj3;->b:Lh11;

    return-void
.end method
