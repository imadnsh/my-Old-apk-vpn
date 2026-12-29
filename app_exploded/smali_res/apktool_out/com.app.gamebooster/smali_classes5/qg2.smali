.class public final synthetic Lqg2;
.super LFt1;
.source "SourceFile"


# static fields
.field public static final b:Lqg2;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Lqg2;

    const-string v1, "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;"

    const/4 v2, 0x0

    const-class v3, Lkx;

    const-string v4, "outerClassId"

    invoke-direct {v0, v3, v4, v1, v2}, LFt1;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lqg2;->b:Lqg2;

    return-void
.end method


# virtual methods
.method public final get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkx;

    invoke-virtual {p1}, Lkx;->e()Lkx;

    move-result-object p1

    return-object p1
.end method
