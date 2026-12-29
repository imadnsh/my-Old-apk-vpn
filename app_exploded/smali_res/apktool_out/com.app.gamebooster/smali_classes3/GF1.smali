.class public final synthetic LGF1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final b:LGF1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LGF1;

    const-string v4, "loadFunction(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Function;)Lorg/jetbrains/kotlin/descriptors/SimpleFunctionDescriptor;"

    const/4 v5, 0x0

    const/4 v1, 0x2

    const-class v2, LVY0;

    const-string v3, "loadFunction"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LGF1;->b:LGF1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LVY0;

    check-cast p2, Lku1;

    const-string v0, "p0"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "p1"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2}, LVY0;->e(Lku1;)LkS;

    move-result-object p1

    return-object p1
.end method
