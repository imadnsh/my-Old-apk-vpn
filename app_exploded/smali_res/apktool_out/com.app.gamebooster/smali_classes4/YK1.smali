.class public final synthetic LYK1;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements LHe0;


# static fields
.field public static final b:LYK1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, LYK1;

    const-string v4, "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"

    const/4 v5, 0x0

    const/4 v1, 0x3

    const-class v2, LA90;

    const-string v3, "emit"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, LYK1;->b:LYK1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA90;

    check-cast p3, LyF;

    invoke-interface {p1, p2, p3}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
