.class public final synthetic Lmr0;
.super Lbf0;
.source "SourceFile"

# interfaces
.implements Lte0;


# static fields
.field public static final b:Lmr0;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    new-instance v0, Lmr0;

    const-string v4, "<init>()V"

    const/4 v5, 0x0

    const/4 v1, 0x0

    const-class v2, LDZ;

    const-string v3, "<init>"

    invoke-direct/range {v0 .. v5}, Lbf0;-><init>(ILjava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sput-object v0, Lmr0;->b:Lmr0;

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    new-instance v0, LDZ;

    invoke-direct {v0}, LDZ;-><init>()V

    return-object v0
.end method
