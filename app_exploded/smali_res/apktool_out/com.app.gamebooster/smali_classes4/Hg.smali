.class public abstract LHg;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lu12;

.field public static final b:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    new-instance v0, Lu12;

    const-string v1, "nativeInitScope"

    invoke-direct {v0, v1}, Lu12;-><init>(Ljava/lang/String;)V

    sput-object v0, LHg;->a:Lu12;

    new-instance v0, LEb;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LEb;-><init>(I)V

    new-instance v1, Lm11;

    invoke-direct {v1}, Lm11;-><init>()V

    invoke-virtual {v0, v1}, LEb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LEb;

    const/4 v2, 0x3

    invoke-direct {v0, v2}, LEb;-><init>(I)V

    new-instance v2, Lm11;

    invoke-direct {v2}, Lm11;-><init>()V

    invoke-virtual {v0, v2}, LEb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v0, LEb;

    const/4 v3, 0x4

    invoke-direct {v0, v3}, LEb;-><init>(I)V

    new-instance v3, Lm11;

    invoke-direct {v3}, Lm11;-><init>()V

    invoke-virtual {v0, v3}, LEb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    filled-new-array {v1, v2, v3}, [Lm11;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    sput-object v0, LHg;->b:Ljava/util/List;

    return-void
.end method
